package qrsoft.information.dto.input;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.constant.BaseConstant;

@Data
public class DataAmmeterInput {

	@ApiModelProperty(value = "电站id", example = "1")
	private Integer station = BaseConstant.STATION;

	@ApiModelProperty("电表名称")
	private String name;
}
