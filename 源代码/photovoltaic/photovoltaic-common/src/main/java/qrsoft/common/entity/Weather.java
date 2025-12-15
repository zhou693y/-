package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("weather")
public class Weather implements Serializable {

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
	 * 天气名称
	 */
	@TableField("weather_name")
	private String weatherName;

	/**
	 * 天气时间
	 */
	@TableField("weather_time")
	private Date weatherTime;

	/**
	 * 辐照度
	 */
	@TableField("irradiance")
	private Double irradiance;

	/**
	 * 环境温度
	 */
	@TableField("ambient_temperature")
	private Double ambientTemperature;

	/**
	 * 电池板温度
	 */
	@TableField("battery_panel_temperature")
	private Double batteryPanelTemperature;

	/**
	 * 风速
	 */
	@TableField("wind_speed")
	private Double windSpeed;

	/**
	 * 风向
	 */
	@TableField("wind_direction")
	private Double windDirection;
}
