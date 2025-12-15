package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class SysAuthAssignOutput {

	@ApiModelProperty("所有权限的树形结构")
	private List<SysMenuOutput> menuTree;

	@ApiModelProperty("角色拥有的菜单和权限列表")
	private List<SysAuthOrMenuOutput> roleMenuList;
}
