package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import qrsoft.common.constant.BaseConstant;

import java.io.Serializable;
import java.util.Date;

/**
 * 电站运行日报表
 */
@Data
@TableName("power_day_report")
public class PowerDataReport implements Serializable {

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
	 * 日报日期
	 */
	@TableField("report_date")
	private Date reportDate;

	/**
	 * 生成时间
	 */
	@TableField("generate_time")
	private Date generateTime = new Date();

	/**
	 * 天气
	 */
	@TableField("weather")
	private String weather;

	/**
	 * 环境温度
	 */
	@TableField("temperature")
	private Double temperature;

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
	 * 日统计发电量
	 */
	@TableField("kwh")
	private Double kwh;

	/**
	 * 总结
	 */
	@TableField("summary")
	private String summary;
}
