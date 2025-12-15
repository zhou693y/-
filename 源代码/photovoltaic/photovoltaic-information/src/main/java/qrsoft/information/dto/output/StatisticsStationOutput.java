package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.KWhStation;
import qrsoft.common.util.DateUtil;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Data
public class StatisticsStationOutput {

	@ApiModelProperty(value = "查询类型(0:日 1:月)")
	private Integer type;

	@ApiModelProperty("电站发电日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date powerDateDay;

	@ApiModelProperty("电站发电月份")
	@JsonFormat(pattern = "yyyy-MM", timezone = "GMT+8")
	private Date powerDateMonth;

	@ApiModelProperty("发电量")
	private Double kwh;

	@ApiModelProperty("发电效率")
	private Double powerRatio;

	@ApiModelProperty("辐照值")
	private Double radiation;

	/**
	 * 实体类转出参（日）
	 *
	 * @param kWhStation 日电量数据
	 * @return 电站发电量日统计
	 */
	public static StatisticsStationOutput entityToOutputDay(KWhStation kWhStation) {
		StatisticsStationOutput output = new StatisticsStationOutput();
		output.setType(0);
		output.setPowerDateDay(kWhStation.getPowerDate());
		output.setKwh(BigDecimal.valueOf(kWhStation.getKwh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
		output.setPowerRatio(BigDecimal.valueOf(kWhStation.getPowerRatio()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
		output.setRadiation(BigDecimal.valueOf(kWhStation.getRadiation()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
		return output;
	}

	/**
	 * 实体类转出参（月）
	 *
	 * @param map 电站发电量统计map
	 * @return 电站发电量月统计
	 */
	public static List<StatisticsStationOutput> entityToOutputMonth(Map<String, List<KWhStation>> map) {
		List<StatisticsStationOutput> list = new ArrayList<>();
		for (Map.Entry<String, List<KWhStation>> entry : map.entrySet()) {
			StatisticsStationOutput output = new StatisticsStationOutput();
			output.setType(1);
			try {
				output.setPowerDateMonth(DateUtil.stringToDate(entry.getKey(), DateUtil.YYMM));
			} catch (Exception e) {
				output.setPowerDateMonth(null);
			}
			output.setKwh(entry.getValue().stream().mapToDouble(KWhStation::getKwh).sum());
			output.setKwh(BigDecimal.valueOf(output.getKwh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
			output.setPowerRatio(entry.getValue().stream().collect(Collectors.averagingDouble(KWhStation::getPowerRatio)));
			output.setPowerRatio(BigDecimal.valueOf(output.getPowerRatio()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
			output.setRadiation(entry.getValue().stream().mapToDouble(KWhStation::getRadiation).sum());
			output.setRadiation(BigDecimal.valueOf(output.getRadiation()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
			list.add(output);
		}
		return list;
	}
}
