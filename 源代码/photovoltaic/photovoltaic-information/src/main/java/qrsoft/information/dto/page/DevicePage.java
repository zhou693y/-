package qrsoft.information.dto.page;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class DevicePage {

	@ApiModelProperty(value = "设备名称")
	private String name;

	@ApiModelProperty(value = "设备类型", example = "0")
	private Integer type;

	@ApiModelProperty(value = "设备编号")
	private String no;

	@ApiModelProperty("安装日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date installTime;

	@ApiModelProperty("到期日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date endTime;

	@ApiModelProperty(value = "分页查询page", example = "1")
	private Integer page = 1;

	@ApiModelProperty(value = "分页查询limit", example = "10")
	private Integer limit = 10;

}
