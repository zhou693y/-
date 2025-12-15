package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import qrsoft.common.constant.BaseConstant;
import qrsoft.common.entity.*;
import qrsoft.common.util.DateUtil;
import qrsoft.information.dto.input.StatisticsDeviceInput;
import qrsoft.information.dto.input.StatisticsLossInput;
import qrsoft.information.dto.input.StatisticsStationInput;
import qrsoft.information.dto.output.*;
import qrsoft.information.mapper.*;
import qrsoft.information.service.IStatisticsService;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StatisticsServiceImpl implements IStatisticsService {

	@Autowired
	private KWhStationMapper kWhStationMapper;

	@Autowired
	private LossKWhMapper lossKWhMapper;

	@Autowired
	private KWhAmmeterMapper ammeterMapper;

	@Autowired
	private KWhInverterMapper inverterMapper;

	@Autowired
	private StationMapper stationMapper;

	private static final Integer DAY = 0;

	private static final Integer MONTH = 1;

	private static final Integer TYPE_SEARCH = 0;

	private static final Integer NON_TYPE_SEARCH = 1;

	/**
	 * 电站发电量统计
	 *
	 * @param input 电站发电量统计条件
	 * @return 电站发电量统计结果
	 */
	@Override
	public List<StatisticsStationOutput> stationStatistics(StatisticsStationInput input) {
		//查询参数的结束时间处理
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(input.getEnd());
		if (input.getType().equals(MONTH)) {
			calendar.set(Calendar.DAY_OF_MONTH, 0);
			calendar.add(Calendar.MONTH, 1);
			input.setEnd(calendar.getTime());
		}
		//查询时间范围内的全部数据
		QueryWrapper<KWhStation> query = new QueryWrapper<>();
		query.ge("power_date", input.getStart()).le("power_date", input.getEnd());
		List<KWhStation> list = kWhStationMapper.selectList(query);
		//返回参数封装
		if (input.getType().equals(DAY))
			return list.stream().map(StatisticsStationOutput::entityToOutputDay).collect(Collectors.toList());
		else if (input.getType().equals(MONTH)) {
			//根据月份分组
			Map<String, List<KWhStation>> map = new HashMap<>();
			for (KWhStation kWhStation : list) {
				//以年-月作为map的key
				calendar.setTime(kWhStation.getPowerDate());
				String key = calendar.get(Calendar.YEAR) + "-" + (calendar.get(Calendar.MONTH) + 1);
				List<KWhStation> kWhStations = map.containsKey(key) ? map.get(key) : new ArrayList<>();
				kWhStations.add(kWhStation);
				map.put(key, kWhStations);
			}
			//数据转换
			return StatisticsStationOutput.entityToOutputMonth(map);
		} else return new ArrayList<>();
	}

	/**
	 * 设备发电量统计
	 *
	 * @param input 设备发电量统计条件
	 * @return 设备发电量统计结果
	 */
	@Override
	public List<StatisticsDeviceOutput> deviceStatistics(StatisticsDeviceInput input) {
		//查询参数的结束时间处理
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(input.getEnd());
		if (input.getType().equals(DAY)) {
			calendar.add(Calendar.DAY_OF_YEAR, 1);
			input.setEnd(calendar.getTime());
		} else if (input.getType().equals(MONTH)) {
			calendar.add(Calendar.MONTH, 1);
			calendar.set(Calendar.DAY_OF_MONTH, 0);
			input.setEnd(calendar.getTime());
		}
		Station station = stationMapper.getSimpleById(BaseConstant.STATION);
		//根据设备类型查询不同的数据并对结果数据进行封装返回
		if (input.getDeviceType().equals(BaseConstant.DEVICE_AMMETER)) {
			QueryWrapper<KWhAmmeter> query = new QueryWrapper<>();
			query.select("power_date", "kwh", "ammeter");
			query.ge("power_date", input.getStart()).lt("power_date", input.getEnd());
			if (!input.getDeviceName().isEmpty()) query.in("ammeter", input.getDeviceName());
			List<KWhAmmeter> ammeters = ammeterMapper.selectList(query);
			if (input.getType().equals(MONTH)) return StatisticsDeviceOutput.ammeterToOutputMonth(ammeters, station);
			else if (input.getType().equals(DAY)) return StatisticsDeviceOutput.ammeterToOutputDay(ammeters, station);
			else throw new RuntimeException("查询类型错误");
		} else if (input.getDeviceType().equals(BaseConstant.DEVICE_INVERTER)) {
			QueryWrapper<KWhInverter> query = new QueryWrapper<>();
			query.select("power_date", "kwh", "inverter");
			query.ge("power_date", input.getStart()).lt("power_date", input.getEnd());
			if (!input.getDeviceName().isEmpty()) query.in("inverter", input.getDeviceName());
			List<KWhInverter> inverters = inverterMapper.selectList(query);
			if (input.getType().equals(MONTH)) return StatisticsDeviceOutput.inverterToOutputMonth(inverters, station);
			else if (input.getType().equals(DAY)) return StatisticsDeviceOutput.inverterToOutputDay(inverters, station);
			else throw new RuntimeException("查询类型错误");
		} else throw new RuntimeException("设备类型错误");
	}

	/**
	 * 损失发电量统计
	 *
	 * @param input 损失发电量统计条件
	 * @return 损失发电量统计结果
	 */
	@Override
	public StatisticsLossOutput lossStatistics(StatisticsLossInput input) {
		StatisticsLossOutput output = new StatisticsLossOutput();
		//查询参数结束日期处理
		input.setEnd(DateUtil.addDay(input.getEnd(), 1));
		//损失发电量查询
		QueryWrapper<LossKWh> query = new QueryWrapper<>();
		query.select("loss_date", "loss_kwh", "loss_type");
		query.ge("loss_date", input.getStart()).lt("loss_date", input.getEnd());
		if (input.getLossType() == null) {
			List<LossKWh> list = lossKWhMapper.selectList(query);
			output.setHaveType(NON_TYPE_SEARCH);
			//按照损失类型分组
			Map<Integer, List<LossKWh>> map = new HashMap<>();
			for (LossKWh lossKWh : list) {
				List<LossKWh> lossKWhs = map.containsKey(lossKWh.getLossType()) ? map.get(lossKWh.getLossType()) : new ArrayList<>();
				lossKWhs.add(lossKWh);
				map.put(lossKWh.getLossType(), lossKWhs);
			}
			//数据转换
			output.setNonTypeList(StatisticsLossNonTypeOutput.entityToOutput(map));
		} else {
			query.eq("loss_type", input.getLossType());
			List<LossKWh> list = lossKWhMapper.selectList(query);
			output.setHaveType(TYPE_SEARCH);
			//按照日期进行分组
			Map<Date, List<LossKWh>> map = new HashMap<>();
			for (LossKWh lossKWh : list) {
				List<LossKWh> lossKWhs = map.containsKey(lossKWh.getLossDate()) ? map.get(lossKWh.getLossDate()) : new ArrayList<>();
				lossKWhs.add(lossKWh);
				map.put(lossKWh.getLossDate(), lossKWhs);
			}
			//数据转换
			output.setTypeList(StatisticsLossTypeOutput.entityToOutput(map));
		}
		return output;
	}
}
