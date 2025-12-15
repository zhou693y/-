package qrsoft.information.dto.page;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

/**
 * @ClassName MonitorPage
 * @Description
 * @Author zh
 * @Date 2021/4/13 10:46
 */

@Data
public class MonitorPage {

    @ApiModelProperty(value = "设备类型",required = true, example = "0")
    @NotNull(message = "设备类型不能为空")
    private Integer type;

    @ApiModelProperty(value = "查询类型(0:天，1：月，2：年)",required = true, example = "0")
    @NotNull(message = "查询类型不能为空")
    private Integer dateType;

    @ApiModelProperty(value = "设备名称",required = true)
    @NotNull(message = "设备名称不能为空")
    private List<String> devices;

    @ApiModelProperty(value = "开始日期",required = true)
    @NotNull(message = "开始日期不能为空")
    @JsonFormat(timezone = "GMT+8")
    private Date startDate;

    @ApiModelProperty(value = "结束日期",required = true)
    @NotNull(message = "结束日期不能为空")
    @JsonFormat(timezone = "GMT+8")
    private Date endDate;

    @ApiModelProperty(value = "分页查询page", example = "1")
    private Integer page = 1;

    @ApiModelProperty(value = "分页查询limit", example = "10")
    private Integer limit = 10;
}
