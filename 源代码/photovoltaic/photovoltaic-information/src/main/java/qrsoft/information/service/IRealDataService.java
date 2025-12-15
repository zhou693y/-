package qrsoft.information.service;

import qrsoft.information.dto.output.*;
import qrsoft.information.dto.page.MonitorPage;
import qrsoft.information.dto.vo.ResultPage;

import java.util.List;
import java.util.Map;

public interface IRealDataService {

    /**
     * 设备实时数据查询(设备历史数据查询)
     *
     * @param input 分页查询参数
     * @return 分页查询结果
     */
    List<DeviceRealTimeOutput> pageHistory(MonitorPage input);

    /**
     * 电站发电量查询（电站天发电量查询）
     *
     * @param input 分页查询参数
     * @return 分页查询结果
     */
    ResultPage<StationDailyPowerOutput> pageStationPower(MonitorPage input);

    /**
     * 逆变器实时数据监控
     *
     * @return 分页查询结果
     */
    List<InverterOutput> getInverterData();

    /**
     * 汇流箱实时数据监控
     *
     * @return 分页查询结果
     */
    Map<String, List<CombinerBoxOutput>> getCombinerBoxData();

    /**
     * 电表实时数据监控
     *
     * @return 分页查询结果
     */
    List<MeterOutput> getMeterData();
}
