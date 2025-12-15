package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 发电记录表
 */
@Data
@TableName("station_daily_power")
public class StationDailyPower implements Serializable {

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
	 * 电站发电日期
	 * <p>
	 * yyyy-MM-dd
	 */
	@TableField("power_date")
	private String powerDate;

	/**
	 * 日输入电量
	 */
	@TableField("in_power")
	private Double inPower;

	/**
	 * 日输出电量
	 */
	@TableField("out_power")
	private Double outPower;

	/**
	 * 日发电效率
	 */
	@TableField("power_ratio")
	private Double powerRatio;
}
