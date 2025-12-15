package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class SysRoleAssignOutput {

	@ApiModelProperty("全部角色列表")
	private List<SysRoleOutput> allRole;

	@ApiModelProperty("用户拥有角色列表")
	private List<SysRoleOutput> userRole;
}
