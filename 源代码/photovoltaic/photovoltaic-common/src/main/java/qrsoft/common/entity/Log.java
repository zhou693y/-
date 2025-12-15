package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 操作日志表
 */
@Data
@TableName("log")
public class Log implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 用户id
	 */
	@TableField("user_id")
	private String userId;

	/**
	 * 操作时间
	 */
	@TableField("submit_time")
	private Date submitTime;

	/**
	 * 执行操作
	 */
	@TableField("action")
	private String action;

	/**
	 * 操作内容
	 */
	@TableField("content")
	private String content;
}
