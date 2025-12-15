package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.SysAuth;

@Data
public class SysAuthOutput {

	@ApiModelProperty(value = "id", example = "0")
	private Integer id;

	@ApiModelProperty("权限名称")
	private String name;

	@ApiModelProperty("权限编码")
	private String code;

	@ApiModelProperty(value = "父级id", example = "0")
	private Integer parentId;

	/**
	 * 菜单/权限实体类转权限出参
	 *
	 * @param auth 菜单/权限实体类
	 * @return 权限出参
	 */
	public static SysAuthOutput authToAuthOut(SysAuth auth) {
		SysAuthOutput output = new SysAuthOutput();
		output.setId(auth.getId());
		output.setName(auth.getName());
		output.setCode(auth.getCode());
		output.setParentId(auth.getParentId());
		return output;
	}
}
