package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.input.InspectionPlanInput;
import qrsoft.information.dto.output.InspectionPlanDetailOutput;
import qrsoft.information.dto.output.InspectionPlanOutput;
import qrsoft.information.dto.page.InspectionPlanPage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.service.InspectionPlanService;

/**
 * @ClassName InspectionPlanController
 * @Description
 * @Author zh
 * @Date 2021/4/8 16:57
 */

@RestController
@RequestMapping("/inspectionPlan")
@Api(tags = "巡检计划管理")
public class InspectionPlanController {

    @Autowired
    private InspectionPlanService planService;

    @PostMapping("/pageByParam")
    @SysLog(action = "巡检计划分页查询")
    @ApiOperation(value = "巡检计划分页查询")
    public WrappedResult<ResultPage<InspectionPlanOutput>> pagePlanByParam(@RequestBody InspectionPlanPage input) {
        ResultPage<InspectionPlanOutput> outputs = planService.pagePlanByParam(input);
        return WrappedResult.successWrappedResult(outputs);
    }

    @GetMapping("/detail/{id}")
    @SysLog(action = "获取巡检计划详情")
    @ApiOperation(value = "获取巡检计划详情")
    public WrappedResult<InspectionPlanInput> detailPlan(@ApiParam(value = "巡检计划id", required = true, example = "0") @PathVariable Integer id) {
        InspectionPlanInput output = planService.detailPlan(id);
        return WrappedResult.successWrappedResult(output);
    }

    @GetMapping("/view/{id}")
    @SysLog(action = "查看巡检计划")
    @ApiOperation(value = "查看巡检计划")
    public WrappedResult<InspectionPlanDetailOutput> viewPlan(@ApiParam(value = "巡检计划id", required = true, example = "0") @PathVariable Integer id) {
        InspectionPlanDetailOutput output = planService.viewPlan(id);
        return WrappedResult.successWrappedResult(output);
    }

    @PostMapping("/save")
    @SysLog(action = "巡检计划保存")
    @ApiOperation(value = "巡检计划保存")
    public WrappedResult<Boolean> saveOrUpdatePlan(@RequestBody @Validated InspectionPlanInput input) {
        planService.saveOrUpdatePlan(input);
        return WrappedResult.successWrappedResult(true);
    }

    @GetMapping("/delete/{id}")
    @SysLog(action = "删除巡检计划")
    @ApiOperation(value = "删除巡检计划")
    public WrappedResult<Boolean> deletePlan(@ApiParam(value = "巡检计划id", required = true, example = "0") @PathVariable Integer id) {
        planService.deletePlan(id);
        return WrappedResult.successWrappedResult(true);
    }
}
