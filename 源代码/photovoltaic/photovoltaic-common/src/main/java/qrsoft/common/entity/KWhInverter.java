package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("k_wh_inverter")
public class KWhInverter implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 日期
	 */
	@TableField("power_date")
	private Date powerDate;

	/**
	 * 日统计发电量
	 */
	@TableField("kwh")
	private Double kwh;

	/**
	 * 逆变器名称
	 */
	@TableField("inverter")
	private String inverter;

	/**
	 * 电表名称
	 */
	@TableField("ammeter")
	private String ammeter;
}
