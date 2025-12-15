package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户表
 */
@Data
@TableName("sys_user")
public class SysUser implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 用户编号
	 */
	@TableField("no")
	private String no;

	/**
	 * 用户名
	 */
	@TableField("name")
	private String name;

	/**
	 * 用户密码
	 */
	@TableField("password")
	private String password;

	/**
	 * 姓名
	 */
	@TableField("true_name")
	private String trueName;

	/**
	 * 手机
	 */
	@TableField("phone")
	private String phone;

	/**
	 * 邮箱
	 */
	@TableField("e_mail")
	private String eMail;

	/**
	 * 用户类型（0：普通用户    1：管理员）
	 */
	@TableField("type")
	private Integer type = 0;

	/**
	 * 备注
	 */
	@TableField("memo")
	private String memo;

	/**
	 * 删除状态
	 * <p>
	 * 0:正常，1:删除
	 */
	@TableField("del_flag")
	@TableLogic(value = "0", delval = "1")
	private Integer delFlag = 0;

}
