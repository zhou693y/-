package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName WorkOrder
 * @Description 故障工单表
 * @Author zh
 * @Date 2021/4/6 16:40
 */

@Data
@TableName("work_order")
public class WorkOrder {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 工单标题
     */
    @TableField("title")
    private String title;

    /**
     * 工单生成类型(0自动生成  1、手动生成)
     */
    @TableField("type")
    private Integer type;

    /**
     * 故障描述
     */
    @TableField("order_desc")
    private String orderDesc;

    /**
     * 设备类型(外键)
     */
    @TableField("device_type")
    private Integer deviceType;

    /**
     * 提报人员id
     */
    @TableField("user")
    private Integer user;

    /**
     * 所属电站id
     */
    @TableField("station")
    private Integer station;

    /**
     * 工单状态(1：新建  2、处理中  3、已解决  4、关闭)
     */
    @TableField("status")
    private Integer status;

    /**
     * 故障发生时间
     */
    @TableField("exception_time")
    private Date exceptionTime;

    /**
     * 预计处理时间
     */
    @TableField("forecast_time")
    private Date forecastTime;

    /**
     * 所属异常ID
     */
    @TableField("exception")
    private Integer exception;

    /**
     * 删除状态（0：正常  1：删除）
     */
    @TableField("del_flag")
    private Integer delFlag;
}
