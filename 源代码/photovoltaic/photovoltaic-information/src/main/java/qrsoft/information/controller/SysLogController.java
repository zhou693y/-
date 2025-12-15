package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.dto.output.SysLogOutput;
import qrsoft.information.dto.page.SysLogPage;
import qrsoft.information.service.ISysLogService;

@RestController
@RequestMapping("/log")
@Api(tags = "操作日志操作")
public class SysLogController {

	@Autowired
	private ISysLogService logService;

	@PostMapping("/pageByParam")
	@SysLog(action = "操作日志分页查询")
	@ApiOperation(value = "操作日志分页查询")
	public WrappedResult<ResultPage<SysLogOutput>> pageByParam(@RequestBody SysLogPage input) {
		ResultPage<SysLogOutput> outputs = logService.pageByParam(input);
		return WrappedResult.successWrappedResult(outputs);
	}

	@GetMapping("/detail/{id}")
	@SysLog(action = "获取日志详情")
	@ApiOperation(value = "获取日志详情")
	public WrappedResult<SysLogOutput> detail(@ApiParam(value = "日志id", required = true, example = "0") @PathVariable Integer id) {
		SysLogOutput output = logService.detail(id);
		return WrappedResult.successWrappedResult(output);
	}
}
