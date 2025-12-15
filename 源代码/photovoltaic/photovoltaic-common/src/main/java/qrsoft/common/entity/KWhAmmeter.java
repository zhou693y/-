package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("k_wh_ammeter")
public class KWhAmmeter implements Serializable {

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
	 * 今日结束电表数据
	 */
	@TableField("end_kwh")
	private Double endKwh;

	/**
	 * 电表名称
	 */
	@TableField("ammeter")
	private String ammeter;
}
