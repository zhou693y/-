package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class AmmeterInverterOutput {

	@ApiModelProperty("电表名称")
	private String ammeterName;

	@ApiModelProperty("电表发电量")
	private Double ammeter;

	@ApiModelProperty("逆变器发电量")
	private Double inverter;
}
