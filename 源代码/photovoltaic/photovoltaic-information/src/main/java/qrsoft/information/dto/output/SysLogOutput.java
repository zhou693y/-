package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class SysLogOutput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty(value = "用户id", example = "0")
	private String userId;

	@ApiModelProperty("用户信息")
	private SysUserSimpleOutput user;

	@ApiModelProperty("操作时间")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date submitTime;

	@ApiModelProperty("执行操作")
	private String action;

	@ApiModelProperty("操作内容")
	private String content;
}
