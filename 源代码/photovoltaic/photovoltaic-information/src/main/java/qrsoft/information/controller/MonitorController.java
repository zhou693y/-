package qrsoft.information.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import qrsoft.information.aspect.SysLog;
import qrsoft.information.dto.output.*;
import qrsoft.information.dto.page.MonitorPage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.service.IRealDataService;

import java.util.List;
import java.util.Map;

/**
 * @ClassName DataMonitorController
 * @Description
 * @Author zh
 * @Date 2021/4/13 9:07
 */
@RestController
@RequestMapping("/monitor")
@Api(tags = "数据监控管理")
public class MonitorController {

    @Autowired
    private IRealDataService realDataService;

    @PostMapping("/historyData")
    @SysLog(action = "设备实时数据查询(设备历史数据查询)")
    @ApiOperation(value = "设备实时数据查询(设备历史数据查询)")
    public WrappedResult<List<DeviceRealTimeOutput>> pageHistory(@Validated @RequestBody MonitorPage input) {
        List<DeviceRealTimeOutput> outputs = realDataService.pageHistory(input);
        return WrappedResult.successWrappedResult(outputs);
    }

    @PostMapping("/stationPower")
    @SysLog(action = "电站发电量查询（电站天发电量查询）")
    @ApiOperation(value = "电站发电量查询（电站天发电量查询）")
    public WrappedResult<ResultPage<StationDailyPowerOutput>> pageStationPower(@RequestBody MonitorPage input) {
        ResultPage<StationDailyPowerOutput> outputs = realDataService.pageStationPower(input);
        return WrappedResult.successWrappedResult(outputs);
    }

    @GetMapping("/inverter")
    @SysLog(action = "逆变器实时数据监控")
    @ApiOperation(value = "逆变器实时数据监控")
    public WrappedResult<List<InverterOutput>> getInverterData() {
        List<InverterOutput> outputs = realDataService.getInverterData();
        return WrappedResult.successWrappedResult(outputs);
    }

    @GetMapping("/combinerBox")
    @SysLog(action = "汇流箱实时数据监控")
    @ApiOperation(value = "汇流箱实时数据监控")
    public WrappedResult<Map<String, List<CombinerBoxOutput>>> getCombinerBoxData() {
        Map<String, List<CombinerBoxOutput>> outputs = realDataService.getCombinerBoxData();
        return WrappedResult.successWrappedResult(outputs);
    }

    @GetMapping("/meter")
    @SysLog(action = "电表实时数据监控")
    @ApiOperation(value = "电表实时数据监控")
    public WrappedResult<List<MeterOutput>> getMeterData() {
        List<MeterOutput> outputs = realDataService.getMeterData();
        return WrappedResult.successWrappedResult(outputs);
    }
}
