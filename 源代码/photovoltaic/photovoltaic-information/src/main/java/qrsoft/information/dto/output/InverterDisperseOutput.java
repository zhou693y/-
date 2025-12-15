package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class InverterDisperseOutput {

	@ApiModelProperty("平均发电量")
	private Double averageKWh;

	@ApiModelProperty("离散率")
	private Double standardDeviation;

	@ApiModelProperty("总发电量")
	private Double allKWh;

	@ApiModelProperty("当日辐照")
	private Double irradiance;

	@ApiModelProperty("平均发电效率")
	private Double averagePowerRatio;

	@ApiModelProperty("逆变器发电数据")
	private List<KWhInverterOutput> kwhInverter;
}
