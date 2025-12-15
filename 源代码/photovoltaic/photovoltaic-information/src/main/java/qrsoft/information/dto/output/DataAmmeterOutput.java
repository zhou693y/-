package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class DataAmmeterOutput {

	@ApiModelProperty(value = "电站id")
	private Integer station;

	@ApiModelProperty(value = "电表名称")
	private String name;

	@ApiModelProperty(value = "创建时间")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date createTime;

	@ApiModelProperty(value = "逆变器输出值")
	private String inverter;

	@ApiModelProperty(value = "电表输出值")
	private Double ammeter;
}
