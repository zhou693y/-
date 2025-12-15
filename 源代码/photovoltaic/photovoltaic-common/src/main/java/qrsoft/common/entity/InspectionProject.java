package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @ClassName InspectionProject
 * @Description
 * @Author zh
 * @Date 2021/4/8 15:45
 */

@Data
@TableName("inspection_project")
public class InspectionProject implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 巡检项目名称
     */
    @TableField("name")
    private String name;

    /**
     * 设备类型(外键)
     */
    @TableField("device_type")
    private Integer deviceType;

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
