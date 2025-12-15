package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class StationAllAndAverOutput {

	@ApiModelProperty(value = "累计发电量")
	private Double allKWh;

	@ApiModelProperty(value = "日均发电量")
	private Double averageKWh;

	@ApiModelProperty(value = "累计收入，单位：万元")
	private Double allInCome;

	@ApiModelProperty(value = "日均收入，单位：万元")
	private Double averageInCome;

	@ApiModelProperty(value = "今日收入，单位：万元")
	private Double todayInCome;

	@ApiModelProperty(value = "总CO2减排量，单位：t")
	private Double allReduceCO2;

	@ApiModelProperty(value = "总节煤量，单位：t")
	private Double allReduceCoal;

	@ApiModelProperty(value = "日均CO2减排量，单位：t")
	private Double averageReduceCO2;

	@ApiModelProperty(value = "日均节煤量，单位：t")
	private Double averageReduceCoal;
}
