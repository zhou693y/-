package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.output.FaultOutput;
import qrsoft.information.dto.page.FaultPage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.service.IFaultService;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/fault")
@Api(tags = "阈值异常记录")
public class FaultController {

	@Autowired
	private IFaultService faultService;

	@PostMapping("pageByParam")
	@SysLog(action = "阈值异常记录分页查询")
	@ApiOperation(value = "阈值异常记录分页查询")
	public WrappedResult<ResultPage<FaultOutput>> pageByParam(@Validated @RequestBody FaultPage input) {
		ResultPage<FaultOutput> outputs = faultService.pageByParam(input);
		return WrappedResult.successWrappedResult(outputs);
	}

	@GetMapping("/detail/{id}")
	@SysLog(action = "阈值异常记录详情")
	@ApiOperation(value = "阈值异常记录详情")
	private WrappedResult<FaultOutput> detail(@ApiParam(value = "阈值异常记录id", required = true, example = "0") @PathVariable Integer id) {
		FaultOutput output = faultService.detail(id);
		return WrappedResult.successWrappedResult(output);
	}
}
