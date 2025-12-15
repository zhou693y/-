package qrsoft.information.dto.output;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName WorkOrderHistoryOutput
 * @Description
 * @Author zh
 * @Date 2021/4/13 13:29
 */
@Data
public class WorkOrderHistoryOutput {

    /**
     * 主键ID
     */
    @ApiModelProperty("主键ID")
    private Integer id;

    /**
     * 工单ID
     */
    @ApiModelProperty("工单ID")
    private Integer workOrder;

    /**
     * 处理人
     */
    @ApiModelProperty("处理人")
    private Integer user;

    /**
     * 处理人姓名
     */
    @ApiModelProperty("处理人姓名")
    private String userName;

    /**
     * 处理时间
     */
    @ApiModelProperty("处理时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date handleTime;

    /**
     * 处理方式(1:维护 2：更换设备  3：其他)
     */
    @ApiModelProperty("处理方式(1:维护 2：更换设备  3：其他)")
    private Integer handleMethod;

    /**
     * 工单处理状态(1：新建 2、处理中  3、已解决  4、关闭)
     */
    @ApiModelProperty("工单处理状态(1：新建 2、处理中  3、已解决  4、关闭)")
    private Integer orderStatus;

    /**
     * 处理描述
     */
    @ApiModelProperty("处理描述")
    private String handleDesc;
}
