package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.PowerDataReport;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class PowerDataReportOutput {

	@ApiModelProperty("id")
	private Integer id;

	@ApiModelProperty("电站id")
	private Integer station;

	@ApiModelProperty("日报日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date reportDate;

	@ApiModelProperty("生成时间")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
	private Date generateTime;

	@ApiModelProperty("天气")
	private String weather;

	@ApiModelProperty("环境温度")
	private Double temperature;

	@ApiModelProperty("辐照值")
	private Double radiation;

	@ApiModelProperty("发电效率")
	private Double powerRatio;

	@ApiModelProperty("日统计发电量")
	private Double kwh;

	@ApiModelProperty("总结")
	private String summary;

	/**
	 * 电站运行日报实体类转出参
	 *
	 * @param dataReport 电站运行日报实体类
	 * @return 电站运行日报出参
	 */
	public static PowerDataReportOutput entityToOutput(PowerDataReport dataReport) {
		PowerDataReportOutput output = new PowerDataReportOutput();
		output.setId(dataReport.getId());
		output.setStation(dataReport.getStation());
		output.setReportDate(dataReport.getReportDate());
		output.setGenerateTime(dataReport.getGenerateTime());
		output.setWeather(dataReport.getWeather());
		output.setSummary(dataReport.getSummary());
		output.setTemperature(dataReport.getTemperature());
		output.setRadiation(BigDecimal.valueOf(dataReport.getRadiation()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
		output.setPowerRatio(dataReport.getPowerRatio());
		output.setKwh(BigDecimal.valueOf(dataReport.getKwh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
		return output;
	}
}
