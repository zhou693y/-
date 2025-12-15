package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.dto.output.DeviceTypeOutput;
import qrsoft.information.service.IDeviceTypeService;

import java.util.List;

@RestController
@RequestMapping("/deviceType")
@Api(tags = "设备类型相关操作")
public class DeviceTypeController {

	@Autowired
	private IDeviceTypeService typeService;

	@GetMapping("/deviceTypeList")
	@SysLog(action = "设备类型列表")
	@ApiOperation(value = "设备类型列表")
	public WrappedResult<List<DeviceTypeOutput>> deviceTypeList() {
		List<DeviceTypeOutput> outputs = typeService.deviceTypeList();
		return WrappedResult.successWrappedResult(outputs);
	}
}
