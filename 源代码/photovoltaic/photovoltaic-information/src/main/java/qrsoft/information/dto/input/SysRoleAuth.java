package qrsoft.information.dto.input;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Set;

@Data
public class SysRoleAuth {

	@ApiModelProperty(value = "角色id", example = "0", required = true)
	@NotNull(message = "角色id不能为空")
	private Integer roleId;

	@ApiModelProperty(value = "权限id", required = true)
	@NotNull(message = "权限id不能为空")
	private Set<Integer> authIds;
}
