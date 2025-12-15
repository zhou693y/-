package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * @author Created by Young on 2021/4/26
 */
@Data
@TableName("fault_count")
public class FaultCount {
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 电站id
     */
    @TableField("station")
    private Integer station;

    /**
     * 设备类型
     */
    @TableField("type")
    private String type;

    /**
     * 故障数量
     */
    @TableField("count")
    private int count;
}
