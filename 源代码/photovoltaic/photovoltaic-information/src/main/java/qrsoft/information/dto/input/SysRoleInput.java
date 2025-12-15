package qrsoft.information.dto.input;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.SysRole;

import javax.validation.constraints.NotBlank;

@Data
public class SysRoleInput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty(value = "角色名称", required = true)
	@NotBlank(message = "角色名称不能为空")
	private String name;

	@ApiModelProperty(value = "备注")
	private String memo;

	/**
	 * 入参转实体类
	 *
	 * @param role  实体类
	 * @param input 入参
	 */
	public static void inputToEntity(SysRole role, SysRoleInput input) {
		role.setName(input.getName());
		role.setMemo(input.getMemo());
	}
}
