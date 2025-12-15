package qrsoft.common.entity;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import lombok.Data;

/**
 * 经验库表
 */
@Data
@TableName("experience")
public class Experience implements Serializable {
	/**
	* 
	*/
	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 标题
	 */
	@TableField("title")
	private String title;

	/**
	 * 内容
	 */
	@TableField("content")
	private String content;

	/**
	 * 文件
	 */
	@TableField("experience_file")
	private String experienceFile;

	/**
	 * 创建日期
	 */
	@TableField("create_time")
	private Date createTime;

}
