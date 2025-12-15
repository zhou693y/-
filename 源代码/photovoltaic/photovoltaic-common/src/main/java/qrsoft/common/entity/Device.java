package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 设备信息表
 */
@Data
@TableName("device")
public class Device implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 设备编号
	 */
	@TableField("no")
	private String no;

	/**
	 * 设备地址
	 */
	@TableField("device_address")
	private String deviceAddress;

	/**
	 * 设备类型
	 * <p>
	 * 外键
	 */
	@TableField("type")
	private Integer type;

	/**
	 * 设备名称
	 */
	@TableField("name")
	private String name;

	/**
	 * 设备厂家
	 * <p>
	 * 外键
	 */
	@TableField("factory")
	private Integer factory;

	/**
	 * 设备厂家
	 * <p>
	 * 
	 */
	@TableField(exist = false)
	private String factoryName;

	/**
	 * 数据采集仪编号
	 * <p>
	 * 关联自己采集仪ID
	 */
	@TableField("dai_id")
	private Integer daiId;

	/**
	 * 规格
	 */
	@TableField("specifications")
	private String specifications;

	/**
	 * 型号
	 */
	@TableField("model")
	private String model;

	/**
	 * 到期时间
	 */
	@TableField("end_time")
	private Date endTime;

	/**
	 * 安装时间
	 */
	@TableField("install_time")
	private Date installTime;

	/**
	 * 备注
	 */
	@TableField("memo")
	private String memo;
}
