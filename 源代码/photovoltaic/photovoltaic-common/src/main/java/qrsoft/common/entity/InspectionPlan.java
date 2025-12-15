package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @ClassName InspectionPlan
 * @Description
 * @Author zh
 * @Date 2021/4/8 15:45
 */

@Data
@TableName("inspection_plan")
public class InspectionPlan implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 巡检计划名称
     */
    @TableField("name")
    private String name;

    /**
     * 计划开始日期(不能早于当天时间)
     */
    @TableField("begin_date")
    private Date beginDate;

    /**
     * 计划结束日期(不能超过本年度12月31日)
     */
    @TableField("end_date")
    private Date endDate;

    /**
     * 巡检计划名称
     */
    @TableField("intervals")
    private Integer intervals;

    /**
     * 巡检时长(默认0（不能超过巡检时间间隔)
     */
    @TableField("duration")
    private Integer duration;

    /**
     * 所属电站id
     */
    @TableField("station")
    private Integer station;

    /**
     * 备注
     */
    @TableField("memo")
    private String memo;

    /**
     * 删除标示(0使用，1删除)
     */
    @TableField("del_flag")
    private Integer delFlag = 0;
}
