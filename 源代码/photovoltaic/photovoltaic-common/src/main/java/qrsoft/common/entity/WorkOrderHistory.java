package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.apache.ibatis.javassist.SerialVersionUID;

import java.util.Date;

/**
 * @ClassName WorkOrderHistory
 * @Description 故障工单历史表
 * @Author zh
 * @Date 2021/4/6 16:58
 */

@Data
@TableName("work_order_history")
public class WorkOrderHistory {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;

    /**
     * 工单ID
     */
    @TableField("work_order")
    private Integer workOrder;

    /**
     * 处理人
     */
    @TableField("user")
    private Integer user;

    /**
     * 处理时间
     */
    @TableField("handle_time")
    private Date handleTime;

    /**
     * 处理方式(1:维护 2：更换设备  3：其他)
     */
    @TableField("handle_method")
    private Integer handleMethod;

    /**
     * 工单处理状态(1：新建 2、处理中  3、已解决  4、关闭)
     */
    @TableField("order_status")
    private Integer orderStatus;

    /**
     * 处理描述
     */
    @TableField("handle_desc")
    private String handleDesc;

}
