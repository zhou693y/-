package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.input.PowerDataReportInput;
import qrsoft.information.dto.output.PowerDataReportOutput;
import qrsoft.information.dto.page.PowerDataReportPage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.service.IPowerDataReportService;

@RestController
@RequestMapping("powerDataReport")
@Api(tags = "电站运行日报相关操作")
public class PowerDataReportController {

	@Autowired
	private IPowerDataReportService powerDataReportService;

	@PostMapping("/update")
	@SysLog(action = "电站运行日报修改")
	@ApiOperation(value = "电站运行日报修改")
	public WrappedResult<Boolean> update(@Validated @RequestBody PowerDataReportInput input) {
		powerDataReportService.update(input);
		return WrappedResult.successWrappedResult(true);
	}

	@PostMapping("/pageByParam")
	@SysLog(action = "电站运行日报分页查询")
	@ApiOperation(value = "电站运行日报分页查询")
	public WrappedResult<ResultPage<PowerDataReportOutput>> pageByParam(@Validated @RequestBody PowerDataReportPage input) {
		ResultPage<PowerDataReportOutput> output = powerDataReportService.pageByParam(input);
		return WrappedResult.successWrappedResult(output);
	}

	@GetMapping("/detail/{id}")
	@SysLog(action = "电站运行日报详情")
	@ApiOperation(value = "电站运行日报详情")
	public WrappedResult<PowerDataReportOutput> detail(@ApiParam(value = "电站运行日报id", required = true, example = "0") @PathVariable Integer id) {
		PowerDataReportOutput output = powerDataReportService.detail(id);
		return WrappedResult.successWrappedResult(output);
	}
}
