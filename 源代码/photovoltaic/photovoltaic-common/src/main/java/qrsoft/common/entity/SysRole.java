package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;

/**
 * 角色表
 */
@Data
@TableName("sys_role")
public class SysRole implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 角色名称
	 */
	@TableField("name")
	private String name;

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
