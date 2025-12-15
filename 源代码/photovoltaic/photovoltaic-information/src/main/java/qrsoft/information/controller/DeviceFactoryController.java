package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.dto.input.DeviceFactoryInput;
import qrsoft.information.dto.output.DeviceFactoryOutput;
import qrsoft.information.dto.page.DeviceFactoryPage;
import qrsoft.information.service.IDeviceFactoryService;
/**
 * @ClassName ExperienceController
 * @Description 设备厂商控制类
 * @Author HL
 */
@RestController
@RequestMapping("/factory")
@Api(tags = "设备厂商相关操作")
public class DeviceFactoryController {

	@Autowired
	private IDeviceFactoryService deviceFactoryService;

	@PostMapping("/save")
	@SysLog(action = "设备厂商信息保存/修改")
	@ApiOperation(value = "设备厂商信息")
	public WrappedResult<Boolean> saveOrUpdate(@RequestBody DeviceFactoryInput input) {
		deviceFactoryService.saveOrUpdate(input);
		return WrappedResult.successWrappedResult(true);
	}

	@PostMapping("/pageByParam")
	@SysLog(action = "设备厂商信息分页查询")
	@ApiOperation(value = "设备厂商信息分页查询")
	public WrappedResult<ResultPage<DeviceFactoryOutput>> pageByParam(@RequestBody DeviceFactoryPage input) {
		ResultPage<DeviceFactoryOutput> outputs = deviceFactoryService.pageByParam(input);
		return WrappedResult.successWrappedResult(outputs);
	}

	@GetMapping("/delete/{id}")
	@SysLog(action = "删除设备厂商")
	@ApiOperation(value = "删除设备厂商")
	public WrappedResult<Boolean> delete(
			@ApiParam(value = "设备厂商id", required = true, example = "0") @PathVariable Integer id) {
		deviceFactoryService.delete(id);
		return WrappedResult.successWrappedResult(true);
	}

	@GetMapping("/detail/{id}")
	@SysLog(action = "获取设备厂商")
	@ApiOperation(value = "获取设备厂商")
	public WrappedResult<DeviceFactoryOutput> detail(
			@ApiParam(value = "设备厂商id", required = true, example = "0") @PathVariable Integer id) {
		DeviceFactoryOutput output = deviceFactoryService.detail(id);
		return WrappedResult.successWrappedResult(output);
	}

	@GetMapping("/factoryList")
	@SysLog(action = "获取厂商列表")
	@ApiOperation(value = "获取厂商列表")
	public WrappedResult<List<DeviceFactoryOutput>> factoryList() {
		List<DeviceFactoryOutput> outputs = deviceFactoryService.factoryList();
		return WrappedResult.successWrappedResult(outputs);
	}
}
