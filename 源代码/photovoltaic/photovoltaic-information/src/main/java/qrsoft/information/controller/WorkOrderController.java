package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.input.HandleOrderInput;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.dto.input.WorkOrderInput;
import qrsoft.information.dto.output.WorkOrderOutput;
import qrsoft.information.dto.page.WorkOrderPage;
import qrsoft.information.service.IWorkOrderService;

/**
 * @ClassName WorkOrderController
 * @Description 故障工单控制类
 * @Author zh
 * @Date 2021/4/6 15:49
 */
@RestController
@RequestMapping("/workerOrder")
@Api(tags = "故障工单管理")
public class WorkOrderController {

    @Autowired
    private IWorkOrderService workOrderService;

    @PostMapping("/pageByParam")
    @SysLog(action = "故障工单分页查询")
    @ApiOperation(value = "故障工单分页查询")
    public WrappedResult<ResultPage<WorkOrderOutput>> pageByParam(@RequestBody WorkOrderPage input) {
        ResultPage<WorkOrderOutput> outputs = workOrderService.pageByParam(input);
        return WrappedResult.successWrappedResult(outputs);
    }

    @GetMapping("/detail/{id}")
    @SysLog(action = "获取工单详情")
    @ApiOperation(value = "获取工单详情")
    public WrappedResult<WorkOrderOutput> detail(@ApiParam(value = "工单id", required = true, example = "0") @PathVariable Integer id) {
        WorkOrderOutput output = workOrderService.detail(id);
        return WrappedResult.successWrappedResult(output);
    }

    @PostMapping("/save")
    @SysLog(action = "故障工单保存")
    @ApiOperation(value = "故障工单保存")
    public WrappedResult<Boolean> saveOrUpdate(@RequestBody @Validated WorkOrderInput input) {
        workOrderService.saveOrUpdate(input);
        return WrappedResult.successWrappedResult(true);
    }

    @GetMapping("/delete/{id}")
    @SysLog(action = "删除工单")
    @ApiOperation(value = "删除工单")
    public WrappedResult<Boolean> delete(@ApiParam(value = "工单id", required = true, example = "0") @PathVariable Integer id) {
        workOrderService.delete(id);
        return WrappedResult.successWrappedResult(true);
    }

    @PostMapping("/handle")
    @SysLog(action = "故障工单处理")
    @ApiOperation(value = "故障工单处理")
    public WrappedResult<Boolean> handleOrder(@RequestBody @Validated HandleOrderInput input) {
        workOrderService.handleOrder(input);
        return WrappedResult.successWrappedResult(true);
    }
}
