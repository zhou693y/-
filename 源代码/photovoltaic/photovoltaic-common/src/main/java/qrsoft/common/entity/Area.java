package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 行政区域县区信息表
 */
@Data
@TableName("area")
public class Area implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 区县编码
	 */
	@TableField("area_code")
	private String areaCode;

	/**
	 * 区县名称
	 */
	@TableField("area")
	private String area;

	/**
	 * 地市编码
	 */
	@TableField("city_code")
	private String cityCode;
}
