package qrsoft.common.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * 逆变器数据
 */
@Data
public class DataInverter implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 电站id
	 */
	private Integer station;

	/**
	 * 电表名称
	 */
	private String ammeterName;

	/**
	 * 逆变器名称
	 */
	private String name;

	/**
	 * 创建时间
	 */
	private String createTime;

	/**
	 * 直流柜输出值
	 */
	private String dcCabinet;

	/**
	 * 逆变器输出值
	 */
	private String inverter;
}
