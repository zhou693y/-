package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.input.DeviceInput;
import qrsoft.information.dto.input.ThresholdInput;
import qrsoft.information.dto.output.DeviceOutPut;
import qrsoft.information.dto.output.ThresholdOutput;
import qrsoft.information.dto.page.DevicePage;
import qrsoft.information.dto.page.ThresholdPage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.service.IDeviceService;
import qrsoft.information.service.IThresholdService;

import java.util.List;

/**
 * @ClassName ThresholdController
 * @Description
 * @Author zh
 * @Date 2021/4/13 9:29
 */
@RestController
@Api(tags = "阈值管理")
@RequestMapping("threshold")
public class ThresholdController {

    @Autowired
    private IThresholdService thresholdService;

    @PostMapping("/pageByParam")
    @SysLog(action = "阈值信息分页查询")
    @ApiOperation(value = "阈值信息分页查询")
    public WrappedResult<ResultPage<ThresholdOutput>> pageByParam(@RequestBody ThresholdPage input) {
        ResultPage<ThresholdOutput> outputs = thresholdService.pageByParam(input);
        return WrappedResult.successWrappedResult(outputs);
    }

    @ApiOperation(value = "保存阈值")
    @SysLog(action = "保存阈值")
    @PostMapping("/save")
    public WrappedResult<Boolean> saveOrUpdate(@Validated @RequestBody ThresholdInput input) {
        thresholdService.saveOrUpdate(input);
        return WrappedResult.successWrappedResult(true);
    }

    @GetMapping("/detail/{id}")
    @SysLog(action = "获取阈值")
    @ApiOperation(value = "获取阈值")
    public WrappedResult<ThresholdOutput> detail(
            @ApiParam(value = "阈值id", required = true, example = "0") @PathVariable Integer id) {
        ThresholdOutput output = thresholdService.detail(id);
        return WrappedResult.successWrappedResult(output);
    }

}
