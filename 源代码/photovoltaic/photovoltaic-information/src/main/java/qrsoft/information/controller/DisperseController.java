package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.input.CombinerBoxDisperseInput;
import qrsoft.information.dto.input.InverterDisperseInput;
import qrsoft.information.dto.output.CombinerBoxDisperseOutput;
import qrsoft.information.dto.output.InverterDisperseOutput;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.service.IDisperseService;

import java.util.List;

@RestController
@RequestMapping("/disperse")
@Api(tags = "离散率分析")
public class DisperseController {

	@Autowired
	private IDisperseService disperseService;

	@PostMapping("/inverter")
	@ApiOperation(value = "逆变器离散率分析")
	@SysLog(action = "逆变器离散率分析")
	public WrappedResult<InverterDisperseOutput> inverterDisperse(@Validated @RequestBody InverterDisperseInput input) {
		InverterDisperseOutput output = disperseService.inverterDisperse(input);
		return WrappedResult.successWrappedResult(output);
	}

	@PostMapping("/combinerBox")
	@ApiOperation(value = "汇流箱离散率分析")
	@SysLog(action = "汇流箱离散率分析")
	public WrappedResult<List<CombinerBoxDisperseOutput>> combinerBoxDisperse(@Validated @RequestBody CombinerBoxDisperseInput input) {
		List<CombinerBoxDisperseOutput> outputs = disperseService.combinerBoxDisperse(input);
		return WrappedResult.successWrappedResult(outputs);
	}
}
