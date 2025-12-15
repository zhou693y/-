package qrsoft.information.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import qrsoft.common.entity.Device;
import qrsoft.common.entity.DeviceFactory;
import qrsoft.common.util.SQLUtil;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.DeviceInput;
import qrsoft.information.dto.output.DeviceFactoryOutput;
import qrsoft.information.dto.output.DeviceOutPut;
import qrsoft.information.dto.page.DevicePage;
import qrsoft.information.mapper.DeviceFactoryMapper;
import qrsoft.information.mapper.DeviceMapper;
import qrsoft.information.service.IDeviceService;

/**
 * @ClassName DeviceServiceImpl
 * @Description 设备实现类
 * @Author HL
 * @Date 2021/4/6 16:22
 */
@Service
public class DeviceServiceImpl implements IDeviceService {

	@Autowired
	private DeviceMapper deviceMapper;

	@Autowired
	private DeviceFactoryMapper deviceFactoryMapper;

	/**
	 * 设备数据保存/修改
	 *
	 * @param input 设备数据
	 */
	@Override
	public void saveOrUpdate(DeviceInput input) {
		// 根据名统计数量
		Integer count = deviceMapper.countByName(input.getName());
		// 获取对应的实体
		Device device = input.getId() == null ? new Device() : deviceMapper.selectById(input.getId());
		// 修改时判断对应的数据是否存在
		if (input.getId() != null && device == null)
			throw new RuntimeException("设备不存在或已删除");
		// 判断设备名称是否被占用
		if (input.getId() == null && count != 0)
			throw new RuntimeException("该名称已使用");
		if (input.getId() != null && !device.getName().equals(input.getName()) && count != 0)
			throw new RuntimeException("该名称已使用");
		// 入参转实体类
		DeviceInput.inputToEntity(device, input);
		// 保存数据
		int i = input.getId() == null ? deviceMapper.insert(device) : deviceMapper.updateById(device);
		// 验证保存是否成功
		if (i != 1)
			throw new RuntimeException("设备数据保存失败");

	}

	/**
	 * 删除设备
	 *
	 * @param id 设备id
	 */
	@Override
	public void delete(Integer id) {
		int i = deviceMapper.deleteById(id);
		if (i != 1) throw new RuntimeException("删除失败");
	}

	/**
	 * 设备信息分页查询
	 *
	 * @param input 查询参数
	 * @return ResultPage<DeviceOutPut>
	 */
	@Override
	public ResultPage<DeviceOutPut> pageByParam(DevicePage input) {
		QueryWrapper<Device> query = new QueryWrapper<>();
		// 查询条件-设备名称
		if (StringUtils.isNotBlank(input.getName())) query.like("name", SQLUtil.filter(input.getName()));
		// 查询条件-设备编号
		if (StringUtils.isNotBlank(input.getNo())) query.like("no", SQLUtil.filter(input.getNo()));
		// 查询条件-设备类型
		if (input.getType() != null) query.eq("type", input.getType());
		// 安装日期
		if (input.getInstallTime() != null) query.ge("install_time", input.getInstallTime());
		// 到期日期
		if (input.getEndTime() != null) query.ge("end_time", input.getEndTime());
		// 倒序
		query.orderByDesc("id");
		// 分页条件
		Page<Device> page = new Page<>(input.getPage(), input.getLimit());
		// 查询结果
		Page<Device> devicePage = deviceMapper.selectPage(page, query);
		// 数据转换及返回值封装
		ResultPage<DeviceOutPut> outputs = new ResultPage<>(devicePage);
		List<DeviceOutPut> list = devicePage.getRecords().stream()
				.map(DeviceOutPut::entityToOutput).collect(Collectors.toList());
		for (DeviceOutPut output : list) {
			if (null != output.getFactory()) {
				DeviceFactory deviceFactory = deviceFactoryMapper.selectById(output.getFactory());
				if (null != deviceFactory.getName()) {
					String factoryName = deviceFactory.getName();
					output.setFactoryName(factoryName);
				}
			}
		}
		outputs.setList(list);
		return outputs;
	}

	/**
	 * 获取设备详情
	 *
	 * @param id 设备id
	 * @return DeviceOutPut
	 */
	@Override
	public DeviceOutPut detail(Integer id) {
		Device device = deviceMapper.selectById(id);
		if (device == null) throw new RuntimeException("设备不存在或已删除");
		return DeviceOutPut.entityToOutput(device);
	}

	/**
	 * 获取设备详情
	 *
	 * @param type 设备类型
	 * @return DeviceOutPut
	 */
	@Override
	public List<DeviceOutPut> getDeviceByType(Integer type) {
		QueryWrapper<Device> query = new QueryWrapper<>();
		// 查询字段
		query.select("id", "name", "no");
		// 查询条件
		query.eq("type", type);
		List<Device> list = deviceMapper.selectList(query);
		return list.stream().map(DeviceOutPut::entityToOutput).collect(Collectors.toList());
	}

	/**
	 * 获取设备列表
	 *
	 * @return 设备信息列表
	 */
	@Override
	public List<DeviceOutPut> deviceList() {
		QueryWrapper<Device> query = new QueryWrapper<>();
		// 查询字段
		query.select("id", "name");
		List<Device> list = deviceMapper.selectList(query);
		return list.stream().map(DeviceOutPut::entityToOutput).collect(Collectors.toList());
	}

}
