package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import qrsoft.common.constant.BaseConstant;

import java.io.Serializable;
import java.util.Date;

/**
 * 损失发电量表
 */
@Data
@TableName("loss_kwh")
public class LossKWh implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 类型
	 * <p>
	 * 1：逆变器  2：电表  3：停电  4：计划  5：其他
	 */
	@TableField("loss_type")
	private Integer lossType;

	/**
	 * 日期
	 */
	@TableField("loss_date")
	private Date lossDate;

	/**
	 * 所属电站id
	 */
	@TableField("station")
	private Integer station = BaseConstant.STATION;

	/**
	 * 损失发电量
	 */
	@TableField("loss_kwh")
	private Double lossKwh;

	/**
	 * 描述
	 */
	@TableField("loss_description")
	private String lossDescription;

	/**
	 * 损失分类
	 * <p>
	 * 0：自然损耗，1：故障停电
	 */
	@TableField("fault_type")
	private Integer faultType = 0;

	/**
	 * 电站发电量id
	 */
	@TableField("kwh_station")
	private Integer kwhStation;

}
