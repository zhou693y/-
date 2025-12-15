package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.Device;
import qrsoft.common.entity.Station;
import qrsoft.common.entity.WorkOrder;
import qrsoft.common.entity.WorkOrderHistory;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

/**
 * @ClassName WorkOrderOutput
 * @Description
 * @Author zh
 * @Date 2021/4/6 16:34
 */
@Data
public class WorkOrderOutput {

    @ApiModelProperty("工单id")
    private Integer id;

    @ApiModelProperty("设备类型")
    private Integer deviceType;

    @ApiModelProperty("故障设备id")
    private List<Integer> devices;

    @ApiModelProperty("故障设备名称")
    private List<String> deviceNames;

    @ApiModelProperty("工单名称")
    private String title;

    @ApiModelProperty("工单来源(0自动生成  1、手动生成)")
    private Integer type;

    @ApiModelProperty("故障开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date exceptionTime;

    @ApiModelProperty("处理人员id")
    private List<Integer> operateUsers;

    @ApiModelProperty("处理人员姓名")
    private List<String> operateUserNames;

    @ApiModelProperty(value = "提报人员id")
    private Integer user;

    @ApiModelProperty(value = "提报人员姓名")
    private String userName;

    @ApiModelProperty("预计恢复时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date forecastTime;

    @ApiModelProperty("工单状态(1：新建 2、处理中  3、已解决  4、关闭)")
    private Integer status;

    @ApiModelProperty(value = "故障现象")
    private String orderDesc;

    @ApiModelProperty("处理记录")
    private List<WorkOrderHistoryOutput> historyList;

    public static WorkOrderOutput entityToOutput(WorkOrder order) {
        WorkOrderOutput output = new WorkOrderOutput();
        output.setId(order.getId());
        output.setDeviceType(order.getDeviceType());
        output.setTitle(order.getTitle());
        output.setExceptionTime(order.getExceptionTime());
        output.setForecastTime(order.getForecastTime());
        output.setType(order.getType());
        output.setStatus(order.getStatus());
        output.setUser(order.getUser());
        output.setOrderDesc(order.getOrderDesc());
        return output;
    }
}
