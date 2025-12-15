package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class StationMonthPowerOutput {

	@ApiModelProperty(value = "电站简略信息")
	private StationSimpleOutput stationInfo;

	@ApiModelProperty(value = "发电量")
	private Double allKWh;

	@ApiModelProperty(value = "发电效率")
	private Double powerRatio;
}
