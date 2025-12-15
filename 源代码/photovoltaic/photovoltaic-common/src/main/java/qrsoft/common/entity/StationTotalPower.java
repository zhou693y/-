package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 电站系统各项统计值
 * <p>
 * 自发电之日起到目前的发电情况的统计信息，只有一条记录
 */
@Data
@TableName("station_total_power")
public class StationTotalPower implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 发电总输入量
	 */
	@TableField("total_in_power")
	private Double totalInPower;

	/**
	 * 发电总输出量
	 */
	@TableField("total_out_power")
	private Double totalOutPower;

	/**
	 * 发电天数
	 * <p>
	 * 包含今天
	 */
	@TableField("total_day")
	private Integer totalDay;

	/**
	 * 发电月数
	 * <p>
	 * 包含本月
	 */
	@TableField("total_month")
	private Integer totalMonth;

	/**
	 * 发电年数
	 * <p>
	 * 包含本年
	 */
	@TableField("total_year")
	private Integer totalYear;

	/**
	 * 发电开始日期
	 * <p>
	 * yyyy-MM-dd
	 */
	@TableField("start_date")
	private Date startDate;

	/**
	 * 最近一次统计时间
	 * <p>
	 * yyyy-MM-dd hh-mm-ss
	 */
	@TableField("update_time")
	private Date updateTime;
}
