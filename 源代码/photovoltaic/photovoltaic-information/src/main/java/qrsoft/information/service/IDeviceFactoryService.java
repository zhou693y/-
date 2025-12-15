package qrsoft.information.service;

import java.util.List;

import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.DeviceFactoryInput;
import qrsoft.information.dto.output.DeviceFactoryOutput;
import qrsoft.information.dto.page.DeviceFactoryPage;

/**
 * @ClassName IDeviceFactoryService
 * @Description 设备厂商接口类
 * @Author HL
 * @Date 2021/4/6 16:22
 */
public interface IDeviceFactoryService {

	/**
	 * 设备厂商数据保存/修改
	 *
	 * @param input 设备厂商数据
	 */
	void saveOrUpdate(DeviceFactoryInput input);

	/**
	 * 删除设备厂商
	 *
	 * @param id 设备厂商id
	 */
	void delete(Integer id);

	/**
	 * 设备厂商信息分页查询
	 *
	 * @param page 查询参数
	 * @return ResultPage<DeviceFactoryOutput>
	 */
	ResultPage<DeviceFactoryOutput> pageByParam(DeviceFactoryPage page);

	/**
	 * 获取设备厂商详情
	 *
	 * @param id 设备厂商id
	 * @return DeviceFactoryOutput
	 */
	DeviceFactoryOutput detail(Integer id);

	/**
	 * 获取设备厂商列表
	 *
	 * @return 设备厂商信息列表
	 */
	List<DeviceFactoryOutput> factoryList();

}
