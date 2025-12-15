package qrsoft.information.dto.input;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @ClassName InspectionPointInput
 * @Description
 * @Author zh
 * @Date 2021/4/8 17:43
 */

@Data
public class InspectionPointInput {

    @ApiModelProperty(value = "主键id", required = true)
    private Integer id;

    @ApiModelProperty(value = "巡检点名称", required = true)
    @NotBlank(message = "巡检点名称不能为空")
    private String name;

    @ApiModelProperty(value = "所属巡检项目", required = true)
    @NotNull(message = "所属巡检项目不能为空")
    private Integer project;

    @ApiModelProperty(value = "巡检点设备")
    private List<Integer> deviceList;

    @ApiModelProperty(value = "所属巡检内容及事项")
    private List<Integer> itemList;

    @ApiModelProperty(value = "备注")
    private String memo;
}
