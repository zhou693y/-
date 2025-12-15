package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.SysAuth;

import java.util.ArrayList;
import java.util.List;

@Data
public class SysMenuOutput {

	@ApiModelProperty(value = "id", example = "0")
	private Integer id;

	@ApiModelProperty("菜单名称")
	private String name;

	@ApiModelProperty("菜单Url")
	private String menuUrl;

	@ApiModelProperty("菜单图标")
	private String menuIcon;

	@ApiModelProperty(value = "菜单顺序", example = "0")
	private Integer menuOrder;

	@ApiModelProperty(value = "父级id", example = "0")
	private Integer parentId;

	@ApiModelProperty("菜单包含权限")
	private List<SysAuthOutput> authList;

	@ApiModelProperty("菜单包含菜单")
	private List<SysMenuOutput> menuList;

	/**
	 * 菜单/权限实体类转菜单出参
	 *
	 * @param auth 菜单/权限实体类
	 * @return 菜单出参
	 */
	public static SysMenuOutput entityToOutput(SysAuth auth) {
		SysMenuOutput output = new SysMenuOutput();
		output.setId(auth.getId());
		output.setParentId(auth.getParentId());
		output.setName(auth.getName());
		output.setMenuUrl(auth.getMenuUrl());
		output.setMenuIcon(auth.getMenuIcon());
		output.setMenuOrder(auth.getMenuOrder());
		output.setMenuList(new ArrayList<>());
		return output;
	}
}
