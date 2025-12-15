package qrsoft.datagenerate.schedule;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import qrsoft.common.constant.BaseConstant;
import qrsoft.common.util.DateUtil;
import qrsoft.datagenerate.conf.StationLogConf;

/**
 * 电站模拟数据生成器
 */
@Component
public class StationDataTask {

	@Autowired
	private StationLogConf stationLogConf;

	/**
	 * 创建电站整套日志文件(不包含气象日志)
	 * <p>
	 * 6-18点，每15秒执行一次
	 */
	@Scheduled(cron = "*/15 * 6-18 * * *")
	public void generateStationLog() {
		// 电站日志文件产生和写入
		stationLogConf.generateStationData(BaseConstant.STATION,DateUtil.currentDateStr(DateUtil.YYMMDD_HHMMSS));
		System.out.println("有太阳，产生一次电站日志信息，时间：" + DateUtil.currentDateStr(DateUtil.YYMMDD_HHMMSS) + "。下次产生将在15秒后运行。");
	}

	/**
	 * 创建电站气象日志文件
	 * <p>
	 * 1小时启动一次
	 */
	@Scheduled(fixedDelay = 1000 * 60 * 60)
	public void generateStationWeatherLog() {
		// 气象日志文件产生和写入
		stationLogConf.generateStationWeatherData(BaseConstant.STATION,DateUtil.currentDateStr(DateUtil.YYMMDD_HHMMSS));
		System.out.println("产生一次电站气象信息，时间：" + DateUtil.currentDateStr(DateUtil.YYMMDD_HHMMSS) + "。下次产生将在一小时后运行。");
	}
}
