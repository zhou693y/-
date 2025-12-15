package qrsoft.information.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.dto.input.DeviceInput;
import qrsoft.information.dto.output.DeviceFactoryOutput;
import qrsoft.information.dto.output.DeviceOutPut;
import qrsoft.information.dto.page.DevicePage;
import qrsoft.information.service.IDeviceService;

/**
 * @ClassName ExperienceController
 * @Description 设备控制类
 * @Author HL
 */
@RestController
@RequestMapping("/device")
@Api(tags = "设备相关操作")
public class DeviceController {

	@Autowired
	private IDeviceService deviceService;

	@PostMapping("/save")
	public WrappedResult<Boolean> saveOrUpdate(@RequestBody DeviceInput input) {
		deviceService.saveOrUpdate(input);
		return WrappedResult.successWrappedResult(true);
	}

	@PostMapping("/pageByParam")
	@SysLog(action = "设备信息分页查询")
	@ApiOperation(value = "设备信息分页查询")
	public WrappedResult<ResultPage<DeviceOutPut>> pageByParam(@RequestBody DevicePage input) {
		ResultPage<DeviceOutPut> outputs = deviceService.pageByParam(input);
		return WrappedResult.successWrappedResult(outputs);
	}

	@GetMapping("/delete/{id}")
	@SysLog(action = "删除设备")
	@ApiOperation(value = "删除设备")
	public WrappedResult<Boolean> delete(
			@ApiParam(value = "设备id", required = true, example = "0") @PathVariable Integer id) {
		deviceService.delete(id);
		return WrappedResult.successWrappedResult(true);
	}

	@GetMapping("/detail/{id}")
	@SysLog(action = "获取设备")
	@ApiOperation(value = "获取设备")
	public WrappedResult<DeviceOutPut> detail(
			@ApiParam(value = "设备id", required = true, example = "0") @PathVariable Integer id) {
		DeviceOutPut output = deviceService.detail(id);
		return WrappedResult.successWrappedResult(output);
	}

	@GetMapping("/deviceByType/{type}")
	@SysLog(action = "获取设备")
	@ApiOperation(value = "获取设备")
	public WrappedResult<List<DeviceOutPut>> getDeviceByType(
			@ApiParam(value = "设备类型", required = true, example = "0") @PathVariable Integer type) {
		List<DeviceOutPut> output = deviceService.getDeviceByType(type);
		return WrappedResult.successWrappedResult(output);
	}

	@GetMapping("/deviceList")
	@SysLog(action = "获取设备列表")
	@ApiOperation(value = "获取设备列表")
	public WrappedResult<List<DeviceOutPut>> deviceList() {
		List<DeviceOutPut> outputs = deviceService.deviceList();
		return WrappedResult.successWrappedResult(outputs);
	}

}
