package qrsoft.datagenerate.conf;

import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Component;
import qrsoft.common.constant.PathConstant;
import qrsoft.common.entity.*;
import qrsoft.datagenerate.utils.FileOptUtil;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * 电站 配置类
 * 电表-逆变器-直流柜 是一对一的关系；
 * 直流柜和汇流箱是一对多的关系
 * 由于涉及专业光伏知识，各设备输入输出各项参数比较复杂，设备内能源转换原理非常复杂。
 * 为了使学生理解比较容易和案例的便于展示，现做如下简化：
 * 汇流箱：对接多路太阳能电池发电板，每路电池板输出恒定电压，电流在 1-3A 范围内进行随机产生；作用是将对接的所有电流进行加和汇总，进行统一输出。
 * 直流柜：对接多路汇流箱的输出，加和汇总进行统一输出。
 * 逆变器：将直流变为交流，对接一个直流柜输出，转换成交流电功率kW·h输出。
 * 电表：对接一个逆变器输出，向外输出kW·h值。
 * 气象仪：对接一个气象仪的各项输出
 */
@Component
public class StationLogConf {

	/**
	 * 电表名称
	 */
	private final String[] ammeterList = {"01号电表", "02号电表"};

	/**
	 * 电表上次数据
	 */
	private final String[] ammeterLast = {"0.0", "0.0"};

	/**
	 * 逆变器名称
	 * <p>
	 * 对应电表个数
	 */
	private final String[] inverterList = {"01号逆变器", "02号逆变器"};

	/**
	 * 直流柜名称
	 * <p>
	 * 对应逆变器个数
	 */
	private final String[] dcCabinetList = {"01号直流柜", "02号直流柜"};

	/**
	 * 汇流箱名称
	 * <p>
	 * 一维长度对应逆变器个数
	 */
	private final String[][] combinerBoxList = {{"01号汇流箱", "02号汇流箱"}, {"03号汇流箱", "04号汇流箱", "05号汇流箱"}};

	/**
	 * 小数格式化，#表示没有则为空，0表示如果没有则该位补0.
	 */
	private static final DecimalFormat df = new DecimalFormat("######0.000000");

	/**
	 * 产生异常值得判断计数
	 */
	private int count = 1;


	/**
	 * 生产电站的整套数据(不包含气象数据)
	 *
	 * @param station 电站id
	 * @param date    当前时间,格式为yyyy-MM-dd hh:mm:ss
	 */
	public void generateStationData(Integer station, String date) {
		// 遍历电表数组，为每一个电表生产一套数据
		for (int i = 0; i < ammeterList.length; i++) {
			//本电表的本次数据是否存在异常数据
			boolean noError = true;
			// 直流柜预输入值
			List<String> dcCabinet = new ArrayList<>();
			// 1、汇流箱数据，多路(遍历一个直流柜下的对接的多个汇流箱名称)
			for (int j = 0; j < combinerBoxList[i].length; j++) {
				// 汇流箱的多个安培值输入的逗号相隔字符串
				List<String> amperesList = generateAmperes(8);
				// 经过汇流箱设备转换的输出安培值
				double a = randomPercentage();
				if (a > 1.00) noError = false;
				String ampereOut = String.format("%.6f", amperesList.stream().mapToDouble(Double::parseDouble).sum() * a);
				// 放入直流柜预输入值
				dcCabinet.add(ampereOut);
				// 电站id,电表名称,逆变器名称,直流柜名称,汇流箱名称,时间,多个安培值逗号字符串,输出值
				DataCombinerBox combinerBox = new DataCombinerBox();
				combinerBox.setStation(station);
				combinerBox.setAmmeterName(ammeterList[i]);
				combinerBox.setInverterName(inverterList[i]);
				combinerBox.setDcCabinetName(dcCabinetList[i]);
				combinerBox.setName(combinerBoxList[i][j]);
				combinerBox.setCreateTime(date);
				combinerBox.setCombinerBoxIns(amperesList);
				combinerBox.setCombinerBox(ampereOut);
				// 写入汇流箱日志文件
				FileOptUtil.fileWrite(PathConstant.COMBINER_BOX, JSONObject.toJSONString(combinerBox), true);
			}

			// 2、直流柜数据(多个汇流箱输出值逗号分隔字符串，作为直流柜输入),单位是安培
			double b = randomPercentage();
			if (b > 1.0) noError = false;
			// 加和转换，作为直流柜输出值，单位是安培
			String dcCabinetOut = String.format("%.6f", dcCabinet.stream().mapToDouble(Double::parseDouble).sum() * b);
			// 电站id,电表名称,逆变器名称,直流柜名称,时间,多个汇流箱输出值(逗号分隔字符串),直流柜输出值
			DataDCCabinet dataDCCabinet = new DataDCCabinet();
			dataDCCabinet.setStation(station);
			dataDCCabinet.setAmmeterName(ammeterList[i]);
			dataDCCabinet.setInverterName(inverterList[i]);
			dataDCCabinet.setName(dcCabinetList[i]);
			dataDCCabinet.setCreateTime(date);
			dataDCCabinet.setDcCabinetIns(dcCabinet);
			dataDCCabinet.setDcCabinet(dcCabinetOut);
			// 写入直流柜日志文件
			FileOptUtil.fileWrite(PathConstant.DC_CABINET, JSONObject.toJSONString(dataDCCabinet), true);

			// 3、逆变器数据
			double c = randomPercentage();
			if (c > 1.0) noError = false;
			// 逆变器输出(简单理解：1kw.h = 3600000J = U*I*3600(此次是15秒的数据，所以值需要除以15)),单位kw.h
			String inverter = String.format("%.6f", (1000 / (Double.parseDouble(dcCabinetOut) * 15)) * c);
			// 电站id,电表名称,逆变器名称,时间,直流柜输出值,输出值
			DataInverter dataInverter = new DataInverter();
			dataInverter.setStation(station);
			dataInverter.setAmmeterName(ammeterList[i]);
			dataInverter.setName(inverterList[i]);
			dataInverter.setCreateTime(date);
			dataInverter.setDcCabinet(dcCabinetOut);
			dataInverter.setInverter(inverter);
			// 写入逆变器日志文件
			FileOptUtil.fileWrite(PathConstant.INVERTER, JSONObject.toJSONString(dataInverter), true);

			// 4、电表数据
			double d = randomPercentage();
			if (d > 1.0) noError = false;
			// 获取电表输出值,单位kw.h
			String ammeter = String.format("%.6f", Double.parseDouble(inverter) * d + Double.parseDouble(ammeterLast[i]));
			// 保存本次电表值
			if (noError) ammeterLast[i] = ammeter;
			// 电表数据：电站id,电表名称,时间,直流柜输出值,电表输出值
			DataAmmeter dataAmmeter = new DataAmmeter();
			dataAmmeter.setStation(station);
			dataAmmeter.setName(ammeterList[i]);
			dataAmmeter.setCreateTime(date);
			dataAmmeter.setInverter(inverter);
			dataAmmeter.setAmmeter(ammeter);
			// 写入电表日志文件
			FileOptUtil.fileWrite(PathConstant.AMMETER, JSONObject.toJSONString(dataAmmeter), true);
		}
	}

	/**
	 * 生产一个电站的整套数据，不包含气象数据
	 *
	 * @param station 电站id
	 * @param date    时间串 格式为yyyy-MM-dd hh:mm:ss
	 */
	public void generateStationWeatherData(Integer station, String date) {
		Random random = new Random();
		DataWeather weather = new DataWeather();
		weather.setStation(station);
		weather.setName("气象仪");
		weather.setCreateTime(date);
		weather.setIrradiance(random.nextDouble() * 10 + 20);
		weather.setAmbientTemperature(random.nextDouble() * 10 + 20);
		weather.setBatteryPanelTemperature(random.nextDouble() * 10 + 20);
		weather.setWindSpeed((double) random.nextInt(25));
		weather.setWindDirection((double) random.nextInt(360));
		// 写入气象日志文件
		FileOptUtil.fileWrite(PathConstant.WEATHER, JSONObject.toJSONString(weather), true);
	}


	/**
	 * 效率、比例、设备转换率 随机生成方法
	 *
	 * @return 效率、比例、设备转换率
	 */
	private double randomPercentage() {
		if (Math.random() > 0.7) count++;
		// 异常值超过限定值
		if (count == 1000) {
			count = 1;
			return 1.2;
		}
		return Math.random() * 0.50 + 0.50;
	}

	/**
	 * 产生指定个数电流安培值，以逗号分隔的字符串形式返回
	 * <p>
	 * 参数不大于0的正整数，返回 ""
	 *
	 * @param num 大于0的正整数
	 * @return 指定个数电流安培值
	 */
	public static List<String> generateAmperes(int num) {
		List<String> list = new ArrayList<>();
		for (int i = 0; i < num; i++) list.add(df.format(Math.random() * 2.0 + 1.0));
		// 返回结果
		return list;
	}
}
