package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import qrsoft.common.entity.*;
import qrsoft.common.util.SQLUtil;
import qrsoft.information.dto.input.StationPhotoInput;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.StationInput;
import qrsoft.information.dto.output.*;
import qrsoft.information.dto.page.StationPage;
import qrsoft.information.mapper.*;
import qrsoft.information.service.IStationService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StationServiceImpl implements IStationService {

	@Autowired
	private StationMapper stationMapper;

	@Autowired
	private SysUserMapper userMapper;

	@Autowired
	private ProvinceMapper provinceMapper;

	@Autowired
	private CityMapper cityMapper;

	@Autowired
	private AreaMapper areaMapper;

	/**
	 * 电站数据保存/修改
	 *
	 * @param input 电站数据
	 */
	@Override
	@Transactional
	public void saveOrUpdate(StationInput input) {
		//获取对应的实体
		Station station = input.getId() == null ? new Station() : stationMapper.selectById(input.getId());
		if (input.getId() != null && station == null) throw new RuntimeException("电站信息不存在或已删除");
		//根据电站名称统计数量
		Integer count = stationMapper.countByName(input.getName());
		//电站名称不能重复
		if (input.getId() == null && count != 0) throw new RuntimeException("电站名称已使用");
		if (input.getId() != null && !station.getName().equals(input.getName()) && count != 0)
			throw new RuntimeException("电站名称已使用");
		//数据转换
		StationInput.inputToEntity(station, input);
		//数据保存
		int i = input.getId() == null ? stationMapper.insert(station) : stationMapper.updateById(station);
		//数据保存验证
		if (i != 1) throw new RuntimeException("数据保存失败");
	}

	/**
	 * 电站图片修改
	 *
	 * @param input 电站图片参数
	 */
	@Override
	@Transactional
	public void savePhoto(StationPhotoInput input) {
		Station station = stationMapper.selectById(input.getStation());
		if (station == null) throw new RuntimeException("电站信息不存在或已删除");
		station.setPhotoPath(input.getPhoto());
		//数据保存
		int i = stationMapper.updateById(station);
		//数据保存验证
		if (i != 1) throw new RuntimeException("图片信息保存失败");
	}

	/**
	 * 电站数据分页查询
	 *
	 * @param input 分页查询参数
	 * @return 分页查询结果
	 */
	@Override
	public ResultPage<StationSimpleOutput> pageByParam(StationPage input) {
		QueryWrapper<Station> query = new QueryWrapper<>();
		//查询列表字段
		query.select("id", "name", "short_name", "type", "status", "install_capacity", "own", "maintain_person");
		//拆查询条件
		if (StringUtils.isNotBlank(input.getName())) query.like("name", SQLUtil.filter(input.getName()));
		if (input.getType() != null) query.eq("type", input.getType());
		if (input.getStatus() != null) query.eq("status", input.getStatus());
		if (StringUtils.isNotBlank(input.getOwn())) query.like("own", SQLUtil.filter(input.getOwn()));
		if (StringUtils.isNotBlank(input.getMaintainPerson()))
			query.exists("select id from sys_user where id = station.maintain_person and del_flag = 0 and name like '%"
					+ SQLUtil.filter(input.getMaintainPerson()) + "%'");
		query.orderByDesc("id");
		//分页条件
		Page<Station> page = new Page<>(input.getPage(), input.getLimit());
		//拆查询结果
		Page<Station> stationPage = stationMapper.selectPage(page, query);
		//数据转换
		ResultPage<StationSimpleOutput> outputs = new ResultPage<>(stationPage);
		List<StationSimpleOutput> list = stationPage.getRecords().stream().map(StationSimpleOutput::entityToOutput).collect(Collectors.toList());
		//运维负责人    id:人员简略信息
		Map<Integer, SysUserSimpleOutput> maintainMap = new HashMap<>();
		//返回数据封装运维负责人
		for (StationSimpleOutput output : list) {
			//该条数据存在运维负责人信息
			if (output.getMaintainPerson() != null) {
				//maintainMap不存在该人员简略信息
				if (!maintainMap.containsKey(output.getMaintainPerson())) {
					//获取该人员的简略信息并放入maintainMap
					SysUser user = userMapper.getSimpleById(output.getMaintainPerson());
					maintainMap.put(output.getMaintainPerson(), user == null ? null : SysUserSimpleOutput.entityToOutput(user));
				}
				//从maintainMap获取人员简略信息放入返回数据
				output.setMaintainPersonObj(maintainMap.get(output.getMaintainPerson()));
			}
		}
		outputs.setList(list);
		return outputs;
	}

	/**
	 * 电站信息详情
	 *
	 * @param id 电站id
	 * @return 电站详情信息
	 */
	@Override
	public StationOutput detail(Integer id) {
		Station station = stationMapper.selectById(id);
		if (station == null) throw new RuntimeException("电站信息不存在或已删除");
		StationOutput output = StationOutput.entityToOutput(station);
		//获取运维负责人
		if (output.getMaintainPerson() != null) {
			SysUser user = userMapper.getSimpleById(output.getMaintainPerson());
			output.setMaintainPersonObj(user == null ? null : SysUserSimpleOutput.entityToOutput(user));
		}
		//获取电站负责人
		if (output.getStationPerson() != null) {
			SysUser user = userMapper.getSimpleById(output.getStationPerson());
			output.setStationPersonObj(user == null ? null : SysUserSimpleOutput.entityToOutput(user));
		}
		//省信息
		if (output.getProvinceId() != null) {
			Province province = provinceMapper.selectById(output.getProvinceId());
			output.setProvince(province == null ? null : ProvinceOutput.entityToOutput(province));
		}
		//市信息
		if (output.getCityId() != null) {
			City city = cityMapper.selectById(output.getCityId());
			output.setCity(city == null ? null : CityOutput.entityToOutput(city));
		}
		//区县信息
		if (output.getAreaId() != null) {
			Area area = areaMapper.selectById(output.getAreaId());
			output.setArea(area == null ? null : AreaOutput.entityToOutput(area));
		}
		return output;
	}

	/**
	 * 电站信息删除
	 *
	 * @param id 电站id
	 */
	@Override
	@Transactional
	public void delete(Integer id) {
		int i = stationMapper.deleteById(id);
		if (i != 1) throw new RuntimeException("电站信息删除失败");
	}
}
