package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import qrsoft.common.entity.SysAuth;

@EqualsAndHashCode(callSuper = true)
@Data
public class SysAuthOrMenuOutput extends SysAuthOutput {

	@ApiModelProperty(value = "权限类型（0：按钮；1，菜单）", example = "0")
	private Integer type;

	@ApiModelProperty("菜单Url")
	private String menuUrl;

	@ApiModelProperty("菜单图标")
	private String menuIcon;

	@ApiModelProperty(value = "菜单顺序", example = "0")
	private Integer menuOrder;

	/**
	 * 实体转权限/菜单出参
	 *
	 * @param auth 实体类
	 * @return 权限/菜单出参
	 */
	public static SysAuthOrMenuOutput entityToAuthOrMenuOutPut(SysAuth auth) {
		SysAuthOrMenuOutput output = new SysAuthOrMenuOutput();
		output.setId(auth.getId());
		output.setName(auth.getName());
		output.setCode(auth.getCode());
		output.setParentId(auth.getParentId());
		output.setType(auth.getType());
		output.setMenuUrl(auth.getMenuUrl());
		output.setMenuIcon(auth.getMenuIcon());
		output.setMenuOrder(auth.getMenuOrder());
		return output;
	}
}
