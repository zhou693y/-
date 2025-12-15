package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class StationTypePowerOutput {

	@ApiModelProperty(value = "电站类型[0：分布式电站  1：地面式电站  2：大棚电站]", example = "0")
	private Integer type = 0;

	@ApiModelProperty(value = "电站数量")
	private Integer num = 1;

	@ApiModelProperty(value = "发电效率")
	private Double powerRatio;
}
