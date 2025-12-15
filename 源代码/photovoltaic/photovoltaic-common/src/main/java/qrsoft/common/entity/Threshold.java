package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @ClassName Threshold
 * @Description
 * @Author zh
 * @Date 2021/4/13 9:33
 */
@Data
@TableName("threshold")
public class Threshold implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 分类（0：电站  1：汇流箱  2：逆变器  3：直流柜）
     */
    @TableField("classification")
    private Integer classification;

    /**
     * 类型（0：效能比  1：发电量 2:（汇流箱）电流/功率 3：效率 4:（直流柜）电流/功率）
     */
    @TableField("type")
    private Integer type;

    /**
     * 级别（0：低  1：中  2：高）
     */
    @TableField("level")
    private Integer level;

    /**
     * 周期（0：10分钟  1：30分钟  2：45分钟  3：1小时）
     */
    @TableField("cycle")
    private Integer cycle;

    /**
     * 周期开始时间
     */
    @TableField("start_time")
    private Integer startTime;

    /**
     * 周期结束时间
     */
    @TableField("end_time")
    private Integer endTime;

    /**
     * 是否启用（0：启用  1：禁用）
     */
    @TableField("is_enable")
    private Integer isEnable;

    /**
     * 备注
     */
    @TableField("memo")
    private String memo;
}
