package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 故障信息
 */
@Data
@TableName("fault")
public class Fault implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 电站id
	 */
	@TableField("station")
	private Integer station;

	/**
	 * 设备名称
	 */
	@TableField("device_name")
	private String deviceName;

	/**
	 * 设备类型
	 */
	@TableField("device_type")
	private String deviceType;

	/**
	 * 故障描述
	 */
	@TableField("fault_desc")
	private String faultDesc;

	/**
	 * 故障等级
	 */
	@TableField("fault_level")
	private Integer faultLevel;

	/**
	 * 故障时间
	 */
	@TableField("fault_time")
	private Date faultTime;
}
