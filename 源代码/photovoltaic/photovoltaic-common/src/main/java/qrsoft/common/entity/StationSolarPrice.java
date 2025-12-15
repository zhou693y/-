package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 电站电价表
 */
@Data
@TableName("station_solar_price")
public class StationSolarPrice implements Serializable {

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
	 * 电价设置
	 */
	@TableField("price")
	private Double price;

	/**
	 * 实施日期
	 */
	@TableField("begin_date")
	private Date beginDate;

	/**
	 * 备注
	 */
	@TableField("memo")
	private String memo;

	/**
	 * 创建时间
	 */
	@TableField("create_time")
	private Date createTime;
}
