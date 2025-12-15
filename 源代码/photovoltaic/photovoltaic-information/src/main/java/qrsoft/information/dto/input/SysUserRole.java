package qrsoft.information.dto.input;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Set;

@Data
public class SysUserRole {

	@ApiModelProperty(value = "用户id", example = "0", required = true)
	@NotNull(message = "用户id不能为空")
	private Integer userId;

	@ApiModelProperty(value = "角色id", required = true)
	@NotNull(message = "角色id不能为空")
	private Set<Integer> roleIds;
}
