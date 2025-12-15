package qrsoft.information.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import qrsoft.common.entity.DeviceType;
import qrsoft.information.dto.output.DeviceTypeOutput;
import qrsoft.information.mapper.DeviceTypeMapper;
import qrsoft.information.service.IDeviceTypeService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeviceTypeServiceImpl implements IDeviceTypeService {

	@Autowired
	private DeviceTypeMapper typeMapper;

	/**
	 * 设备类型列表
	 *
	 * @return 设备类型列表
	 */
	@Override
	public List<DeviceTypeOutput> deviceTypeList() {
		List<DeviceType> list = typeMapper.selectList(null);
		return list.stream().map(DeviceTypeOutput::entityToOutput).collect(Collectors.toList());
	}
}
