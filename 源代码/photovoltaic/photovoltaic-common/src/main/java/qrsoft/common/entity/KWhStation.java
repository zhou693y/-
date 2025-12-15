package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import qrsoft.common.constant.BaseConstant;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("k_wh_station")
public class KWhStation implements Serializable {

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
	private Integer station = BaseConstant.STATION;

	/**
	 * 辐照值
	 */
	@TableField("radiation")
	private Double radiation;

	/**
	 * 发电效率
	 */
	@TableField("power_ratio")
	private Double powerRatio;

	/**
	 * 日期
	 */
	@TableField("power_date")
	private Date powerDate;

	/**
	 * 日统计发电量
	 */
	@TableField("kwh")
	private Double kwh;
}
