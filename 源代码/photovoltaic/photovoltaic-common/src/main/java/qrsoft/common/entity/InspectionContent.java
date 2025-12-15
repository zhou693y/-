package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName InspectionContent
 * @Description
 * @Author zh
 * @Date 2021/4/8 15:45
 */

@Data
@TableName("inspection_content")
public class InspectionContent implements Serializable {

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
     * 巡检内容
     */
    @TableField("content")
    private String content;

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
