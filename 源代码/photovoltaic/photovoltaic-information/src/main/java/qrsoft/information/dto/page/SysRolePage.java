package qrsoft.information.dto.page;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class SysRolePage {

	@ApiModelProperty(value = "角色名称")
	private String name;

	@ApiModelProperty(value = "分页查询page", example = "1")
	private Integer page = 1;

	@ApiModelProperty(value = "分页查询limit", example = "10")
	private Integer limit = 10;
}
