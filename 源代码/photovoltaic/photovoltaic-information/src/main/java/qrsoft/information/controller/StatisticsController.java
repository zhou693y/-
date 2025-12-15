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
import qrsoft.information.dto.input.StatisticsDeviceInput;
import qrsoft.information.dto.input.StatisticsLossInput;
import qrsoft.information.dto.input.StatisticsStationInput;
import qrsoft.information.dto.output.StatisticsDeviceOutput;
import qrsoft.information.dto.output.StatisticsLossOutput;
import qrsoft.information.dto.output.StatisticsStationOutput;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.service.IStatisticsService;

import java.util.List;

@RestController
@RequestMapping("/statistics")
@Api(tags = "发电量统计")
public class StatisticsController {

	@Autowired
	private IStatisticsService statisticsService;

	@PostMapping("/station")
	@ApiOperation(value = "电站发电量统计")
	@SysLog(action = "电站发电量统计")
	public WrappedResult<List<StatisticsStationOutput>> stationStatistics(@Validated @RequestBody StatisticsStationInput input) {
		List<StatisticsStationOutput> list = statisticsService.stationStatistics(input);
		return WrappedResult.successWrappedResult(list);
	}

	@PostMapping("/device")
	@ApiOperation(value = "设备发电量统计")
	@SysLog(action = "设备发电量统计")
	public WrappedResult<List<StatisticsDeviceOutput>> deviceStatistics(@Validated @RequestBody StatisticsDeviceInput input) {
		List<StatisticsDeviceOutput> list = statisticsService.deviceStatistics(input);
		return WrappedResult.successWrappedResult(list);
	}

	@PostMapping("/lossKwh")
	@ApiOperation(value = "损失发电量统计")
	@SysLog(action = "损失发电量统计")
	public WrappedResult<StatisticsLossOutput> lossStatistics(@Validated @RequestBody StatisticsLossInput input) {
		StatisticsLossOutput output = statisticsService.lossStatistics(input);
		return WrappedResult.successWrappedResult(output);
	}
}
