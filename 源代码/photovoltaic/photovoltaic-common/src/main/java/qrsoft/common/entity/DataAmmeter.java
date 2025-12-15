package qrsoft.common.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * 电表数据
 */
@Data
public class DataAmmeter implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 电站id
	 */
	private Integer station;

	/**
	 * 电表名称
	 */
	private String name;

	/**
	 * 创建时间
	 */
	private String createTime;

	/**
	 * 逆变器输出值
	 */
	private String inverter;

	/**
	 * 电表输出去
	 */
	private String ammeter;
}
