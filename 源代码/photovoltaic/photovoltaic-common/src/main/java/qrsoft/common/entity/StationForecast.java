package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 发电预测表
 */
@Data
@TableName("station_forecast")
public class StationForecast implements Serializable {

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
	 * 预测发电日期
	 * <p>
	 * yyyy-MM-dd
	 */
	@TableField("power_date")
	private Date powerDate;

	/**
	 * 预测此天发电量
	 */
	@TableField("daily_power")
	private Double dailyPower;
}
