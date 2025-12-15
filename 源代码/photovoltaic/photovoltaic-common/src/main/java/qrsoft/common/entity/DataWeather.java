package qrsoft.common.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class DataWeather implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 电站id
	 */
	private Integer station;

	/**
	 * 气象仪名称
	 */
	private String name;

	/**
	 * 创建时间
	 */
	private String createTime;

	/**
	 * 辐照度
	 */
	private Double irradiance;

	/**
	 * 环境温度
	 */
	private Double ambientTemperature;

	/**
	 * 电池板温度
	 */
	private Double batteryPanelTemperature;

	/**
	 * 风速
	 */
	private Double windSpeed;

	/**
	 * 风向
	 */
	private Double windDirection;
}
