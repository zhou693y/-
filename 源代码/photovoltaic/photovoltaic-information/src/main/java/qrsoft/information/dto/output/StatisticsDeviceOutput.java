package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.constant.BaseConstant;
import qrsoft.common.entity.KWhAmmeter;
import qrsoft.common.entity.KWhInverter;
import qrsoft.common.entity.Station;
import qrsoft.common.util.DateUtil;

import java.math.BigDecimal;
import java.util.*;

@Data
public class StatisticsDeviceOutput {

	@ApiModelProperty(value = "查询类型(0:日 1:月)", example = "0")
	private Integer type;

	@ApiModelProperty(value = "电站id")
	private Integer station = BaseConstant.STATION;

	@ApiModelProperty("电站简略信息")
	private StationSimpleOutput stationObj;

	@ApiModelProperty(value = "设备类型")
	private Integer deviceType;

	@ApiModelProperty("设备名称")
	private String deviceName;

	@ApiModelProperty("日期发电量结果数据")
	private List<StatisticsDeviceChildOutput> date;

	/**
	 * 电表发电量转设备发电量出参（天）
	 *
	 * @param kWhAmmeters 电表发电量
	 * @param station     电站信息
	 * @return 设备发电量出参
	 */
	public static List<StatisticsDeviceOutput> ammeterToOutputDay(List<KWhAmmeter> kWhAmmeters, Station station) {
		List<StatisticsDeviceOutput> outputs = new ArrayList<>();
		//根据电表分组
		Map<String, List<KWhAmmeter>> map = new HashMap<>();
		for (KWhAmmeter ammeter : kWhAmmeters) {
			List<KWhAmmeter> list = map.containsKey(ammeter.getAmmeter()) ? map.get(ammeter.getAmmeter()) : new ArrayList<>();
			list.add(ammeter);
			map.put(ammeter.getAmmeter(), list);
		}
		//数据转换
		for (Map.Entry<String, List<KWhAmmeter>> entry : map.entrySet()) {
			StatisticsDeviceOutput output = new StatisticsDeviceOutput();
			output.setType(0);
			output.setStationObj(StationSimpleOutput.entityToOutput(station));
			output.setDeviceType(BaseConstant.DEVICE_AMMETER);
			output.setDeviceName(entry.getKey());
			output.setDate(new ArrayList<>());
			for (KWhAmmeter ammeter : entry.getValue()) {
				StatisticsDeviceChildOutput child = new StatisticsDeviceChildOutput();
				child.setPowerDateDay(ammeter.getPowerDate());
				child.setKwh(BigDecimal.valueOf(ammeter.getKwh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
				output.getDate().add(child);
			}
			outputs.add(output);
		}
		return outputs;
	}

	/**
	 * 电表发电量转设备发电量出参（月）
	 *
	 * @param ammeters 电表发电量
	 * @param station  电站信息
	 * @return 设备发电量出参
	 */
	public static List<StatisticsDeviceOutput> ammeterToOutputMonth(List<KWhAmmeter> ammeters, Station station) {
		List<StatisticsDeviceOutput> outputs = new ArrayList<>();
		Calendar calendar = Calendar.getInstance();
		//根据电表分组
		Map<String, List<KWhAmmeter>> map = new HashMap<>();
		for (KWhAmmeter ammeter : ammeters) {
			List<KWhAmmeter> list = map.containsKey(ammeter.getAmmeter()) ? map.get(ammeter.getAmmeter()) : new ArrayList<>();
			list.add(ammeter);
			map.put(ammeter.getAmmeter(), list);
		}
		//数据封装
		for (Map.Entry<String, List<KWhAmmeter>> entry : map.entrySet()) {
			StatisticsDeviceOutput output = new StatisticsDeviceOutput();
			output.setType(1);
			output.setStationObj(StationSimpleOutput.entityToOutput(station));
			output.setDeviceType(BaseConstant.DEVICE_AMMETER);
			output.setDeviceName(entry.getKey());
			output.setDate(new ArrayList<>());
			//根据月份分组
			Map<String, List<KWhAmmeter>> mapMonth = new HashMap<>();
			for (KWhAmmeter ammeter : entry.getValue()) {
				//以年-月作为map的key
				calendar.setTime(ammeter.getPowerDate());
				String key = calendar.get(Calendar.YEAR) + "-" + calendar.get(Calendar.MONTH);
				List<KWhAmmeter> ammeterList = mapMonth.containsKey(key) ? mapMonth.get(key) : new ArrayList<>();
				ammeterList.add(ammeter);
				mapMonth.put(key, ammeterList);
			}
			for (Map.Entry<String, List<KWhAmmeter>> entryMonth : mapMonth.entrySet()) {
				StatisticsDeviceChildOutput child = new StatisticsDeviceChildOutput();
				try {
					child.setPowerDateMonth(DateUtil.stringToDate(entryMonth.getKey(), DateUtil.YYMM));
				} catch (Exception e) {
					child.setPowerDateMonth(null);
				}
				child.setKwh(entryMonth.getValue().stream().mapToDouble(KWhAmmeter::getKwh).sum());
				child.setKwh(BigDecimal.valueOf(child.getKwh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
				output.getDate().add(child);
			}
			outputs.add(output);
		}
		return outputs;
	}

	/**
	 * 逆变器发电量转设备发电量出参（天）
	 *
	 * @param kWhInverters 逆变器发电量
	 * @param station      电站信息
	 * @return 设备发电量出参
	 */
	public static List<StatisticsDeviceOutput> inverterToOutputDay(List<KWhInverter> kWhInverters, Station station) {
		List<StatisticsDeviceOutput> outputs = new ArrayList<>();
		Map<String, List<KWhInverter>> map = new HashMap<>();
		for (KWhInverter inverter : kWhInverters) {
			List<KWhInverter> list = map.containsKey(inverter.getInverter()) ? map.get(inverter.getInverter()) : new ArrayList<>();
			list.add(inverter);
			map.put(inverter.getInverter(), list);
		}
		//数据转换
		for (Map.Entry<String, List<KWhInverter>> entry : map.entrySet()) {
			StatisticsDeviceOutput output = new StatisticsDeviceOutput();
			output.setType(0);
			output.setStationObj(StationSimpleOutput.entityToOutput(station));
			output.setDeviceType(BaseConstant.DEVICE_INVERTER);
			output.setDeviceName(entry.getKey());
			output.setDate(new ArrayList<>());
			for (KWhInverter inverter : entry.getValue()) {
				StatisticsDeviceChildOutput child = new StatisticsDeviceChildOutput();
				child.setPowerDateDay(inverter.getPowerDate());
				child.setKwh(BigDecimal.valueOf(inverter.getKwh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
				output.getDate().add(child);
			}
			outputs.add(output);
		}
		return outputs;
	}

	/**
	 * 逆变器发电量转设备发电量出参（月）
	 *
	 * @param inverters 逆变器发电量
	 * @param station   电站信息
	 * @return 设备发电量出参
	 */
	public static List<StatisticsDeviceOutput> inverterToOutputMonth(List<KWhInverter> inverters, Station station) {
		List<StatisticsDeviceOutput> outputs = new ArrayList<>();
		Calendar calendar = Calendar.getInstance();
		//根据电表分组
		Map<String, List<KWhInverter>> map = new HashMap<>();
		for (KWhInverter inverter : inverters) {
			List<KWhInverter> list = map.containsKey(inverter.getInverter()) ? map.get(inverter.getInverter()) : new ArrayList<>();
			list.add(inverter);
			map.put(inverter.getInverter(), list);
		}
		//数据封装
		for (Map.Entry<String, List<KWhInverter>> entry : map.entrySet()) {
			StatisticsDeviceOutput output = new StatisticsDeviceOutput();
			output.setType(1);
			output.setStationObj(StationSimpleOutput.entityToOutput(station));
			output.setDeviceType(BaseConstant.DEVICE_INVERTER);
			output.setDeviceName(entry.getKey());
			output.setDate(new ArrayList<>());
			//根据月份分组
			Map<String, List<KWhInverter>> mapMonth = new HashMap<>();
			for (KWhInverter inverter : entry.getValue()) {
				//以年-月作为map的key
				calendar.setTime(inverter.getPowerDate());
				String key = calendar.get(Calendar.YEAR) + "-" + calendar.get(Calendar.MONTH);
				List<KWhInverter> inverterList = mapMonth.containsKey(key) ? mapMonth.get(key) : new ArrayList<>();
				inverterList.add(inverter);
				mapMonth.put(key, inverterList);
			}
			for (Map.Entry<String, List<KWhInverter>> entryMonth : mapMonth.entrySet()) {
				StatisticsDeviceChildOutput child = new StatisticsDeviceChildOutput();
				try {
					child.setPowerDateMonth(DateUtil.stringToDate(entryMonth.getKey(), DateUtil.YYMM));
				} catch (Exception e) {
					child.setPowerDateMonth(null);
				}
				child.setKwh(entryMonth.getValue().stream().mapToDouble(KWhInverter::getKwh).sum());
				child.setKwh(BigDecimal.valueOf(child.getKwh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
				output.getDate().add(child);
			}
			outputs.add(output);
		}
		return outputs;
	}
}
