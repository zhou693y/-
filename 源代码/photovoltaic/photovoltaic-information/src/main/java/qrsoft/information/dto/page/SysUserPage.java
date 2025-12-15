package qrsoft.information.dto.page;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class SysUserPage {

	@ApiModelProperty(value = "用户编号")
	private String no;

	@ApiModelProperty(value = "用户名")
	private String name;

	@ApiModelProperty(value = "姓名")
	private String trueName;

	@ApiModelProperty(value = "手机")
	private String phone;

	@ApiModelProperty(value = "邮箱")
	private String eMail;

	@ApiModelProperty(value = "分页查询page", example = "1")
	private Integer page = 1;

	@ApiModelProperty(value = "分页查询limit", example = "10")
	private Integer limit = 10;
}
