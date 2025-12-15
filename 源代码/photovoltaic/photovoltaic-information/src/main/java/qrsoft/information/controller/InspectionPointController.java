package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.input.InspectionPointInput;
import qrsoft.information.dto.output.InspectionPointDetailOutput;
import qrsoft.information.dto.output.InspectionPointOutput;
import qrsoft.information.dto.page.InspectionPointPage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.service.InspectionPointService;

import java.util.List;

/**
 * @ClassName InspectionPointController
 * @Description
 * @Author zh
 * @Date 2021/4/8 16:57
 */

@RestController
@RequestMapping("/inspectionPoint")
@Api(tags = "巡检点管理")
public class InspectionPointController {

    @Autowired
    private InspectionPointService pointService;

    @PostMapping("/point/pageByParam")
    @SysLog(action = "巡检点分页查询")
    @ApiOperation(value = "巡检点分页查询")
    public WrappedResult<ResultPage<InspectionPointOutput>> pagePointByParam(@RequestBody InspectionPointPage input) {
        ResultPage<InspectionPointOutput> outputs = pointService.pagePointByParam(input);
        return WrappedResult.successWrappedResult(outputs);
    }

    @GetMapping("/pointList")
    @SysLog(action = "获取巡检点列表")
    @ApiOperation(value = "获取巡检点列表")
    public WrappedResult<List<InspectionPointOutput>> getPointList() {
        List<InspectionPointOutput> outputs = pointService.getPointList();
        return WrappedResult.successWrappedResult(outputs);
    }

    @GetMapping("/point/detail/{id}")
    @SysLog(action = "获取巡检点详情")
    @ApiOperation(value = "获取巡检点详情")
    public WrappedResult<InspectionPointInput> detailPoint(@ApiParam(value = "巡检点id", required = true, example = "0") @PathVariable Integer id) {
        InspectionPointInput output = pointService.detailPoint(id);
        return WrappedResult.successWrappedResult(output);
    }

    @GetMapping("/point/view/{id}")
    @SysLog(action = "巡检点查看")
    @ApiOperation(value = "巡检点查看")
    public WrappedResult<InspectionPointDetailOutput> viewPoint(@ApiParam(value = "巡检点id", required = true, example = "0") @PathVariable Integer id) {
        InspectionPointDetailOutput output = pointService.viewPoint(id);
        return WrappedResult.successWrappedResult(output);
    }

    @PostMapping("/point/save")
    @SysLog(action = "巡检点保存")
    @ApiOperation(value = "巡检点保存")
    public WrappedResult<Boolean> saveOrUpdatePoint(@RequestBody @Validated InspectionPointInput input) {
        pointService.saveOrUpdatePoint(input);
        return WrappedResult.successWrappedResult(true);
    }

    @GetMapping("/point/delete/{id}")
    @SysLog(action = "删除巡检点")
    @ApiOperation(value = "删除巡检点")
    public WrappedResult<Boolean> deletePoint(@ApiParam(value = "巡检点id", required = true, example = "0") @PathVariable Integer id) {
        pointService.deletePoint(id);
        return WrappedResult.successWrappedResult(true);
    }
}
