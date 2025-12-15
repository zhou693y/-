package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @ClassName InspectionResult
 * @Description
 * @Author zh
 * @Date 2021/4/8 15:45
 */

@Data
@TableName("inspection_result")
public class InspectionResult implements Serializable {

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
     * 巡检管理id
     */
    @TableField("manage")
    private Integer manage;

    /**
     * 巡检点id
     */
    @TableField("point")
    private Integer point;

    /**
     * 巡检事项id
     */
    @TableField("item")
    private Integer item;

    /**
     * 设备id
     */
    @TableField("device")
    private Integer device;

    /**
     * 提报人id
     */
    @TableField("update_user")
    private Integer updateUser;

    /**
     * 提报时间
     */
    @TableField("update_time")
    private Date updateTime;

    /**
     * 异常状态(0正常，1异常)
     */
    @TableField("exception_status")
    private Integer exceptionStatus;

    /**
     * 异常现象描述
     */
    @TableField("exception_desc")
    private Integer exceptionDesc;

    /**
     * 处理措施
     */
    @TableField("handle_desc")
    private Integer handleDesc;

    /**
     * 删除标示(0使用，1删除)
     */
    @TableField("del_flag")
    private Integer delFlag = 0;
}
