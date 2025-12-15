package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName InspectionItem
 * @Description
 * @Author zh
 * @Date 2021/4/8 15:45
 */

@Data
@TableName("inspection_item")
public class InspectionItem implements Serializable {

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
     * 巡检内容Id
     */
    @TableField("content_id")
    private Integer contentId;

    /**
     * 巡检项目id
     */
    @TableField("project")
    private Integer project;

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
