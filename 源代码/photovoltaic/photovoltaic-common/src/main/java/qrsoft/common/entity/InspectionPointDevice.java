package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName InspectionPointDevice
 * @Description
 * @Author zh
 * @Date 2021/4/8 15:45
 */

@Data
@TableName("inspection_point_device")
public class InspectionPointDevice implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 设备ID
     */
    @TableField("device")
    private Integer device;

    /**
     * 巡检点ID
     */
    @TableField("point")
    private Integer point;

}
