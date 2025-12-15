package qrsoft.information.dto.input;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

/**
 * @ClassName WorkOrderInput
 * @Description 故障工单
 * @Author zh
 * @Date 2021/4/6 18:00
 */

@Data
public class WorkOrderInput {

    /**
     * 主键id
     */
    @ApiModelProperty(value = "主键id", example = "0", required = true)
    private Integer id;

    /**
     * 工单标题
     */
    @ApiModelProperty(value = "工单标题", required = true)
    @NotBlank(message = "工单标题不能为空")
    private String title;

    /**
     * 工单生成类型(0自动生成  1、手动生成)
     */
    @ApiModelProperty(value = "工单来源(0自动生成  1、手动生成)" , required = true)
    @NotNull(message = "工单来源不能为空")
    private Integer type;

    /**
     * 故障描述
     */
    @ApiModelProperty(value = "故障现象", required = true)
    @NotBlank(message = "故障现象不能为空")
    private String orderDesc;

    /**
     * 设备类型(外键)
     */
    @ApiModelProperty(value = "设备类型", required = true)
    @NotNull(message = "设备类型不能为空")
    private Integer deviceType;

    /**
     * 故障设备
     */
    @ApiModelProperty(value = "故障设备", required = true)
    @NotNull(message = "故障设备不能为空")
    private List<Integer> devices;

    /**
     * 提报人员id
     */
    @ApiModelProperty(value = "提报人员id", required = true)
    @NotNull(message = "提报人员不能为空")
    private Integer user;

    /**
     * 故障发生时间
     */
    @ApiModelProperty(value = "故障开始时间", required = true, example = "2021-01-01 12:00")
    @NotNull(message = "故障开始时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date exceptionTime;

    /**
     * 预计处理时间
     */
    @ApiModelProperty(value = "预计恢复时间", required = true, example = "2021-01-01 12:00")
    @NotNull(message = "预计恢复时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date forecastTime;

    /**
     * 工单处理人
     */
    @ApiModelProperty(value = "工单处理人", required = true)
    @NotNull(message = "工单处理人不能为空")
    private List<Integer> operateUsers;

    /**
     * 工单状态
     */
    @ApiModelProperty(value = "工单状态(1：新建 2、处理中  3、已解决  4、关闭)", required = true)
    @NotNull(message = "工单状态不能为空")
    private Integer status;


}
