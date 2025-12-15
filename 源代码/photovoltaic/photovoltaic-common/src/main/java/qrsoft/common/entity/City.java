package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 行政区域地市信息表
 */
@Data
@TableName("city")
public class City implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 地市编码
	 */
	@TableField("city_code")
	private String cityCode;

	/**
	 * 地市名称
	 */
	@TableField("city")
	private String city;

	/**
	 * 省份编码
	 */
	@TableField("province_code")
	private String provinceCode;
}
