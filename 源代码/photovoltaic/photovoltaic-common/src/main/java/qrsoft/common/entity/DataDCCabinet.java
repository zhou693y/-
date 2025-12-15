package qrsoft.common.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 直流柜数据
 */
@Data
public class DataDCCabinet implements Serializable {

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
	private String name;

	/**
	 * 创建时间
	 */
	private String createTime;

	/**
	 * 直流柜输入值
	 * <p>
	 * 多个汇流箱输出值
	 */
	private List<String> dcCabinetIns;

	/**
	 * 直流柜输出值
	 */
	private String dcCabinet;
}
