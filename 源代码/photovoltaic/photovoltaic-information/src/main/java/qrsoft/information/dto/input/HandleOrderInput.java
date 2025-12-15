package qrsoft.information.dto.input;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @ClassName HandleOrderInput
 * @Description
 * @Author zh
 * @Date 2021/4/8 14:46
 */

@Data
public class HandleOrderInput {

    @ApiModelProperty(value = "故障工单id", required = true)
    @NotNull(message = "故障工单不能为空")
    private Integer workOrder;

    @ApiModelProperty(value = "处理人id", required = true)
    @NotNull(message = "处理人不能为空")
    private Integer user;

    @ApiModelProperty(value = "处理方法(1:维护 2：更换设备  3：其他)", required = true)
    @NotNull(message = "处理方法不能为空")
    private Integer handleMethod;

    @ApiModelProperty(value = "工单状态(2、处理中  3、已解决  4、关闭)", required = true)
    @NotNull(message = "工单状态不能为空")
    private Integer orderStatus;

    @ApiModelProperty(value = "工单最新处理措施", required = true)
    @NotBlank(message = "工单最新处理措施不能为空")
    private String handleDesc;
}
