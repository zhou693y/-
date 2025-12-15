package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.SysRole;

@Data
public class SysRoleOutput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty("角色名称")
	private String name;

	@ApiModelProperty(value = "备注")
	private String memo;

	/**
	 * 实体类转返回值
	 *
	 * @param role 实体类
	 * @return 返回值
	 */
	public static SysRoleOutput entityToOutput(SysRole role) {
		SysRoleOutput output = new SysRoleOutput();
		output.setId(role.getId());
		output.setName(role.getName());
		output.setMemo(role.getMemo());
		return output;
	}
}
