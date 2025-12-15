package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.input.LossKWhInput;
import qrsoft.information.dto.output.LossKWhOutput;
import qrsoft.information.dto.page.LossKWhPage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.service.ILossKWhService;

@RestController
@RequestMapping("lossKWh")
@Api(tags = "损失发电量相关操作")
public class LossKWhController {

	@Autowired
	private ILossKWhService lossKWhService;

	@PostMapping("/update")
	@SysLog(action = "损失发电量数据修改")
	@ApiOperation(value = "损失发电量数据修改")
	public WrappedResult<Boolean> saveOrUpdate(@Validated @RequestBody LossKWhInput input) {
		lossKWhService.saveOrUpdate(input);
		return WrappedResult.successWrappedResult(true);
	}

	@PostMapping("/pageByParam")
	@SysLog(action = "损失发电量数据分页查询")
	@ApiOperation(value = "损失发电量数据分页查询")
	public WrappedResult<ResultPage<LossKWhOutput>> pageByParam(@RequestBody LossKWhPage input) {
		ResultPage<LossKWhOutput> outputs = lossKWhService.pageByParam(input);
		return WrappedResult.successWrappedResult(outputs);
	}

	@GetMapping("/detail/{id}")
	@SysLog(action = "损失发电量信息详情")
	@ApiOperation(value = "损失发电量信息详情")
	public WrappedResult<LossKWhOutput> detail(@ApiParam(value = "损失发电量信息id", required = true, example = "0") @PathVariable Integer id) {
		LossKWhOutput output = lossKWhService.detail(id);
		return WrappedResult.successWrappedResult(output);
	}
}
