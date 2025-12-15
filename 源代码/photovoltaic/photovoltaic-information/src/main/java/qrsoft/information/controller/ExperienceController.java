package qrsoft.information.controller;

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
import qrsoft.information.dto.input.ExperienceInput;
import qrsoft.information.dto.output.ExperienceOutPut;
import qrsoft.information.dto.page.ExperiencePage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.service.IExperienceService;
/**
 * @ClassName ExperienceController
 * @Description 经验控制类
 * @Author HL
 */
@RestController
@RequestMapping("/experience")
@Api(tags = "经验相关操作")
public class ExperienceController {

	@Autowired
	private IExperienceService experienceService;

	@PostMapping("/save")
	public WrappedResult<Boolean> saveOrUpdate(@RequestBody ExperienceInput input) {
		experienceService.saveOrUpdate(input);
		return WrappedResult.successWrappedResult(true);
	}

	@PostMapping("/pageByParam")
	@SysLog(action = "经验信息分页查询")
	@ApiOperation(value = "经验信息分页查询")
	public WrappedResult<ResultPage<ExperienceOutPut>> pageByParam(@RequestBody ExperiencePage input) {
		ResultPage<ExperienceOutPut> outputs = experienceService.pageByParam(input);
		return WrappedResult.successWrappedResult(outputs);
	}

	@GetMapping("/delete/{id}")
	@SysLog(action = "删除经验")
	@ApiOperation(value = "删除经验")
	public WrappedResult<Boolean> delete(
			@ApiParam(value = "经验id", required = true, example = "0") @PathVariable Integer id) {
		experienceService.delete(id);
		return WrappedResult.successWrappedResult(true);
	}

	@GetMapping("/detail/{id}")
	@SysLog(action = "获取经验")
	@ApiOperation(value = "获取经验")
	public WrappedResult<ExperienceOutPut> detail(
			@ApiParam(value = "经验id", required = true, example = "0") @PathVariable Integer id) {
		ExperienceOutPut output = experienceService.detail(id);
		return WrappedResult.successWrappedResult(output);
	}
}
