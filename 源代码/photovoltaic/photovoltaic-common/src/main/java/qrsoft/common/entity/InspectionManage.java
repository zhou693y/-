package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @ClassName InspectionManage
 * @Description
 * @Author zh
 * @Date 2021/4/8 15:45
 */

@Data
@TableName("inspection_manage")
public class InspectionManage implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 所属电站id
     */
    @TableField("station")
    private Integer station;

    /**
     * 巡检计划id
     */
    @TableField("plan")
    private Integer plan;

    /**
     * 巡检管理名称
     */
    @TableField("name")
    private String name;

    /**
     * 巡检开始日期
     */
    @TableField("begin_date")
    private Date beginDate;

    /**
     * 巡检结束日期
     */
    @TableField("end_date")
    private Date endDate;

    /**
     * 巡检状态(0未巡检，1巡检中，2已巡检3、未完成)
     */
    @TableField("status")
    private Integer status;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private Date createTime;
}
