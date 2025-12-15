package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.dto.output.AreaOutput;
import qrsoft.information.dto.output.CityOutput;
import qrsoft.information.dto.output.ProvinceOutput;
import qrsoft.information.service.IDictionaryService;

import java.util.List;

@RestController
@RequestMapping("/dictionary")
@Api(tags = "省市区县操作")
public class DictionaryController {

	@Autowired
	private IDictionaryService dictionaryService;

	@GetMapping("provinceList")
	@SysLog(action = "获取省列表")
	@ApiOperation(value = "获取省列表")
	public WrappedResult<List<ProvinceOutput>> provinceList() {
		List<ProvinceOutput> outputs = dictionaryService.provinceList();
		return WrappedResult.successWrappedResult(outputs);
	}

	@GetMapping("cityList/{province}")
	@SysLog(action = "根据省id获取市列表")
	@ApiOperation(value = "根据省id获取市列表")
	public WrappedResult<List<CityOutput>> cityList(@ApiParam(value = "省id", required = true, example = "0") @PathVariable Integer province) {
		List<CityOutput> outputs = dictionaryService.cityList(province);
		return WrappedResult.successWrappedResult(outputs);
	}

	@GetMapping("areaList/{city}")
	@SysLog(action = "根据市id获取区县列表")
	@ApiOperation(value = "根据市id获取区县列表")
	public WrappedResult<List<AreaOutput>> areaList(@ApiParam(value = "市id", required = true, example = "0") @PathVariable Integer city) {
		List<AreaOutput> outputs = dictionaryService.areaList(city);
		return WrappedResult.successWrappedResult(outputs);
	}
}
