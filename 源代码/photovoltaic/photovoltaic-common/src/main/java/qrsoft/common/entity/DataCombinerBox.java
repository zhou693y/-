package qrsoft.common.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class DataCombinerBox implements Serializable {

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
	private String inverterName;

	/**
	 * 直流柜名称
	 */
	private String dcCabinetName;

	/**
	 * 汇流箱名称
	 */
	private String name;

	/**
	 * 创建时间
	 */
	private String createTime;

	/**
	 * 汇流箱输入值
	 */
	private List<String> combinerBoxIns;

	/**
	 * 汇流箱输出值
	 */
	private String combinerBox;
}
