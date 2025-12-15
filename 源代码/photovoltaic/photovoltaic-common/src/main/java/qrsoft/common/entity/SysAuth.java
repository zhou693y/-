package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;

/**
 * 权限表
 */
@Data
@TableName("sys_auth")
public class SysAuth implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 权限名称
	 */
	@TableField("name")
	private String name;

	/**
	 * 权限编码
	 */
	@TableField("code")
	private String code;

	/**
	 * 权限类型（0：按钮；1，菜单）
	 */
	@TableField("type")
	private Integer type = 0;

	/**
	 * 父级id
	 */
	@TableField("parent_id")
	private Integer parentId;

	/**
	 * 菜单Url
	 */
	@TableField("menu_url")
	private String menuUrl;

	/**
	 * 菜单图标
	 */
	@TableField("menu_icon")
	private String menuIcon;

	/**
	 * 菜单顺序
	 */
	@TableField("menu_order")
	private Integer menuOrder;

	/**
	 * 删除状态，0正常，1删除
	 */
	@TableField("del_flag")
	@TableLogic(value = "0", delval = "1")
	private Integer delFlag = 0;
}
