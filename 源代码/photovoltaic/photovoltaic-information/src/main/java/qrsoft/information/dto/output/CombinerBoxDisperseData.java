package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class CombinerBoxDisperseData {

	@ApiModelProperty("汇流箱名称")
	private String combinerBox;

	@ApiModelProperty("发电量")
	private Double kwh;

	@ApiModelProperty("离散率")
	private Double standardDeviation;
}
