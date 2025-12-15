package qrsoft.information.service;

import qrsoft.information.dto.output.DeviceTypeOutput;

import java.util.List;

public interface IDeviceTypeService {

	/**
	 * 设备类型列表
	 *
	 * @return 设备类型列表
	 */
	List<DeviceTypeOutput> deviceTypeList();
}
