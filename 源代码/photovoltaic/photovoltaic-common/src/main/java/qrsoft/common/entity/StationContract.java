package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 合同时间管理表
 */
@Data
@TableName("station_contract")
public class StationContract implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 合同编号
	 */
	@TableField("no")
	private String no;

	/**
	 * 所属电站ID
	 */
	@TableField("station")
	private Integer station;

	/**
	 * 合同开始日期
	 */
	@TableField("begin_date")
	private Date beginDate;

	/**
	 * 合同结束日期
	 */
	@TableField("end_date")
	private Date endDate;

	/**
	 * 合同发电量
	 */
	@TableField("contract_power")
	private Double contractPower;

	/**
	 * 协议效能比
	 */
	@TableField("protocol_pr")
	private Double protocolPr;

	/**
	 * 预计年均辐照值
	 */
	@TableField("avg_radio")
	private Double avgRadio;

	/**
	 * 模拟系统效率
	 */
	@TableField("efficiency")
	private Double efficiency;

	/**
	 * 备注
	 */
	@TableField("memo")
	private String memo;

	/**
	 * 创建时间
	 */
	@TableField("create_time")
	private Date createTime;
}
