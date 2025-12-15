package qrsoft.information.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.springframework.stereotype.Service;
import qrsoft.common.entity.DeviceFactory;
import qrsoft.common.util.SQLUtil;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.DeviceFactoryInput;
import qrsoft.information.dto.output.DeviceFactoryOutput;
import qrsoft.information.dto.page.DeviceFactoryPage;
import qrsoft.information.mapper.DeviceFactoryMapper;
import qrsoft.information.service.IDeviceFactoryService;
/**
 * @ClassName DeviceFactoryServiceImpl
 * @Description 设备厂商实现类
 * @Author HL
 * @Date 2021/4/6 16:22
 */
@Service
public class DeviceFactoryServiceImpl implements IDeviceFactoryService {

	@Autowired
	private DeviceFactoryMapper deviceFactoryMapper;

	/**
	 * 设备厂商数据保存/修改
	 *
	 * @param input 设备厂商数据
	 */
	@Override
	public void saveOrUpdate(DeviceFactoryInput input) {
		// 根据名统计数量
		Integer count = deviceFactoryMapper.countByName(input.getName());
		// 获取对应的实体
		DeviceFactory deviceFactory = input.getId() == null ? new DeviceFactory()
				: deviceFactoryMapper.selectById(input.getId());
		// 修改时判断对应的数据是否存在
		if (input.getId() != null && deviceFactory == null)
			throw new RuntimeException("设备厂商不存在或已删除");
		// 判断厂商名称是否被占用
		if (input.getId() == null && count != 0)
			throw new RuntimeException("该名称已使用");
		if (input.getId() != null && !deviceFactory.getName().equals(input.getName()) && count != 0)
			throw new RuntimeException("该名称已使用");
		// 入参转实体类
		DeviceFactoryInput.inputToEntity(deviceFactory, input);
		// 保存数据
		int i = input.getId() == null ? deviceFactoryMapper.insert(deviceFactory)
				: deviceFactoryMapper.updateById(deviceFactory);
		// 验证保存是否成功
		if (i != 1)
			throw new RuntimeException("设备厂商数据保存失败");

	}

	/**
	 * 删除设备厂商
	 *
	 * @param id 设备厂商id
	 */
	@Override
	public void delete(Integer id) {
		int i = deviceFactoryMapper.deleteById(id);
		if (i != 1)
			throw new RuntimeException("删除失败");

	}

	/**
	 * 设备厂商信息分页查询
	 *
	 * @param input 查询参数
	 * @return ResultPage<DeviceFactoryOutput>
	 */
	@Override
	public ResultPage<DeviceFactoryOutput> pageByParam(DeviceFactoryPage input) {
		QueryWrapper<DeviceFactory> query = new QueryWrapper<>();
		// 查询条件-厂商名称
		if (StringUtils.isNotBlank(input.getName()))
			query.like("name", SQLUtil.filter(input.getName()));
		// 查询条件-联系人
		if (StringUtils.isNotBlank(input.getPerson()))
			query.like("person", SQLUtil.filter(input.getPerson()));
		// 倒序
		query.orderByDesc("id");
		// 分页条件
		Page<DeviceFactory> page = new Page<>(input.getPage(), input.getLimit());
		// 查询结果
		Page<DeviceFactory> rolePage = deviceFactoryMapper.selectPage(page, query);
		// 数据转换及返回值封装
		ResultPage<DeviceFactoryOutput> outputs = new ResultPage<>(rolePage);
		List<DeviceFactoryOutput> list = rolePage.getRecords().stream().map(DeviceFactoryOutput::entityToOutput)
				.collect(Collectors.toList());
		outputs.setList(list);
		return outputs;
	}

	/**
	 * 获取设备厂商详情
	 *
	 * @param id 设备厂商id
	 * @return DeviceFactoryOutput
	 */
	@Override
	public DeviceFactoryOutput detail(Integer id) {
		DeviceFactory deviceFactory = deviceFactoryMapper.selectById(id);
		if (deviceFactory == null)
			throw new RuntimeException("设备厂商不存在或已删除");
		return DeviceFactoryOutput.entityToOutput(deviceFactory);
	}

	/**
	 * 获取设备厂商列表
	 *
	 * @return 设备厂商信息列表
	 */
	@Override
	public List<DeviceFactoryOutput> factoryList() {
		QueryWrapper<DeviceFactory> query = new QueryWrapper<>();
		// 查询字段
		query.select("id", "name");
		List<DeviceFactory> list = deviceFactoryMapper.selectList(query);
		return list.stream().map(DeviceFactoryOutput::entityToOutput).collect(Collectors.toList());
	}

}
