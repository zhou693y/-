package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName WorkOrderDevice
 * @Description 故障工单设备关联表
 * @Author zh
 * @Date 2021/4/6 16:53
 */
@Data
@TableName("work_order_device")
public class WorkOrderDevice implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 工单ID
     */
    @TableField("work_order")
    private Integer workOrder;

    /**
     * 设备ID
     */
    @TableField("device")
    private Integer device;
}
