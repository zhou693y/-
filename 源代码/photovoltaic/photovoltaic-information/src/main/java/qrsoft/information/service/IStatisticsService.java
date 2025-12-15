package qrsoft.information.service;

import qrsoft.information.dto.input.StatisticsDeviceInput;
import qrsoft.information.dto.input.StatisticsLossInput;
import qrsoft.information.dto.input.StatisticsStationInput;
import qrsoft.information.dto.output.StatisticsDeviceOutput;
import qrsoft.information.dto.output.StatisticsLossOutput;
import qrsoft.information.dto.output.StatisticsStationOutput;

import java.util.List;

public interface IStatisticsService {

	/**
	 * 电站发电量统计
	 *
	 * @param input 电站发电量统计条件
	 * @return 电站发电量统计结果
	 */
	List<StatisticsStationOutput> stationStatistics(StatisticsStationInput input);

	/**
	 * 设备发电量统计
	 *
	 * @param input 设备发电量统计条件
	 * @return 设备发电量统计结果
	 */
	List<StatisticsDeviceOutput> deviceStatistics(StatisticsDeviceInput input);

	/**
	 * 损失发电量统计
	 *
	 * @param input 损失发电量统计条件
	 * @return 损失发电量统计结果
	 */
	StatisticsLossOutput lossStatistics(StatisticsLossInput input);
}
