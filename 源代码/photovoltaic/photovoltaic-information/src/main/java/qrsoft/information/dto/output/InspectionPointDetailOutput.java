package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.Device;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

/**
 * @ClassName InspectionPointDetailOutput
 * @Description
 * @Author zh
 * @Date 2021/4/9 10:23
 */

@Data
public class InspectionPointDetailOutput {

    @ApiModelProperty(value = "巡检点名称")
    private String name;

    @ApiModelProperty(value = "巡检点项目")
    private String projectName;

    @ApiModelProperty(value = "巡检内容及事项")
    private List<InspectionItemOutput> itemList;

    @ApiModelProperty(value = "巡检点设备")
    private List<Device> deviceList;

    @ApiModelProperty(value = "备注")
    private String memo;
}
