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
import qrsoft.information.dto.input.AmmeterInverterInput;
import qrsoft.information.dto.input.PredictRealityInput;
import qrsoft.information.dto.output.AmmeterInverterOutput;
import qrsoft.information.dto.output.PredictRealityOutput;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.service.IComparedService;

import java.util.List;

@RestController
@RequestMapping("/compared")
@Api(tags = "发电量对比")
public class ComparedController {

	@Autowired
	private IComparedService comparedService;

	@PostMapping("/ammeterInverter")
	@SysLog(action = "电表/逆变器发电量对比")
	@ApiOperation(value = "电表/逆变器发电量对比")
	public WrappedResult<List<AmmeterInverterOutput>> ammeterInverter(@Validated @RequestBody AmmeterInverterInput input) {
		List<AmmeterInverterOutput> outputs = comparedService.ammeterInverter(input);
		return WrappedResult.successWrappedResult(outputs);
	}

	@PostMapping("/predictReality")
	@SysLog(action = "预计/实际发电量对比")
	@ApiOperation(value = "预计/实际发电量对比")
	public WrappedResult<List<PredictRealityOutput>> predictReality(@Validated @RequestBody PredictRealityInput input) {
		List<PredictRealityOutput> outputs = comparedService.predictReality(input);
		return WrappedResult.successWrappedResult(outputs);
	}
}
