package qrsoft.information.schedule;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import qrsoft.common.constant.BaseConstant;
import qrsoft.common.entity.*;
import qrsoft.common.util.DateUtil;
import qrsoft.information.mapper.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 损失发电计算
 */
@Component
public class LossKWhSchedule {

	@Autowired
	private LossKWhMapper lossKWhMapper;

	@Autowired
	private KWhAmmeterMapper ammeterMapper;

	@Autowired
	private KWhInverterMapper inverterMapper;

	@Autowired
	private KWhStationMapper stationMapper;

	@Autowired
	private WeatherMapper weatherMapper;

	@Autowired
	private PowerDataReportMapper dataReportMapper;

	/**
	 * 计算保存损失发电量数据
	 */
	@Scheduled(cron = "0 30 0 * * *")
	@Transactional
	public void saveLossKWh() {
		//获取今天的时间
		Date today = DateUtil.getToDayDate();
		//获取昨天的时间
		Date yesterday = DateUtil.addDay(today, -1);
		//获取昨天的电表数据和逆变器数据
		List<KWhAmmeter> ammeterList = ammeterMapper.selectList(new QueryWrapper<KWhAmmeter>().eq("power_date", yesterday));
		List<KWhInverter> inverterList = inverterMapper.selectList(new QueryWrapper<KWhInverter>().eq("power_date", yesterday));
		//获取昨天的气象数据
		List<Weather> weatherList = weatherMapper.selectList(new QueryWrapper<Weather>().ge("weather_time", yesterday).lt("weather_time", today));
		//计算平均辐照值
		Double averageIrradiance = weatherList.stream().collect(Collectors.averagingDouble(Weather::getIrradiance));
		//计算平均环境温度
		Double ambientTemperature = weatherList.stream().collect(Collectors.averagingDouble(Weather::getAmbientTemperature));
		//保存电站发电数据
		KWhStation station = new KWhStation();
		station.setPowerDate(yesterday);
		station.setRadiation(averageIrradiance);
		if (!inverterList.isEmpty()) {
			station.setKwh(ammeterList.stream().mapToDouble(KWhAmmeter::getKwh).sum());
			station.setPowerRatio(BigDecimal.valueOf(station.getKwh()).multiply(BigDecimal.valueOf(100)).divide(BigDecimal.valueOf(inverterList.stream().mapToDouble(KWhInverter::getKwh).sum()), 2, BigDecimal.ROUND_HALF_UP).doubleValue());
		} else {
			station.setKwh(0D);
			station.setPowerRatio(0D);
		}
		stationMapper.insert(station);
		//保存电站运行日报
		PowerDataReport dataReport = new PowerDataReport();
		dataReport.setReportDate(yesterday);
		dataReport.setRadiation(averageIrradiance);
		dataReport.setKwh(station.getKwh());
		dataReport.setPowerRatio(station.getPowerRatio());
		dataReport.setTemperature(ambientTemperature);
		dataReportMapper.insert(dataReport);
		//保存损失发电量
		LossKWh lossKWh = new LossKWh();
		lossKWh.setLossType(BaseConstant.DEVICE_AMMETER);
		lossKWh.setLossDate(yesterday);
		lossKWh.setLossKwh(inverterList.isEmpty() || inverterList.stream().mapToDouble(KWhInverter::getKwh).sum() == 0D ? 0D : BigDecimal.valueOf(inverterList.stream().mapToDouble(KWhInverter::getKwh).sum()).subtract(BigDecimal.valueOf(station.getKwh())).doubleValue());
		lossKWh.setKwhStation(station.getId());
		lossKWhMapper.insert(lossKWh);
	}
}
