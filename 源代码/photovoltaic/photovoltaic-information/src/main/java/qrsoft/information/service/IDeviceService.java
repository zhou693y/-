package qrsoft.information.service;

import java.util.List;

import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.DeviceInput;
import qrsoft.information.dto.output.DeviceFactoryOutput;
import qrsoft.information.dto.output.DeviceOutPut;
import qrsoft.information.dto.page.DevicePage;
/**
 * @ClassName IDeviceService
 * @Description 设备接口类
 * @Author HL
 * @Date 2021/4/6 16:22
 */
public interface IDeviceService {

	/**
	 * 设备数据保存/修改
	 *
	 * @param input 设备数据
	 */
	void saveOrUpdate(DeviceInput input);

	/**
	 * 删除设备
	 *
	 * @param id 设备id
	 */
	void delete(Integer id);

	/**
	 * 设备信息分页查询
	 *
	 * @param input 查询参数
	 * @return ResultPage<DeviceOutPut>
	 */
	ResultPage<DeviceOutPut> pageByParam(DevicePage page);

	/**
	 * 获取设备详情
	 *
	 * @param id 设备id
	 * @return DeviceOutPut
	 */
	DeviceOutPut detail(Integer id);

	/**
	 * 获取设备详情
	 *
	 * @param type 设备类型
	 * @return DeviceOutPut
	 */
	List<DeviceOutPut> getDeviceByType(Integer type);
	
	/**
	 * 获取设备列表
	 *
	 * @return 设备信息列表
	 */
	List<DeviceOutPut> deviceList();
}
