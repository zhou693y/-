package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @ClassName InspectionPointOutput
 * @Description
 * @Author zh
 * @Date 2021/4/8 17:31
 */

@Data
public class InspectionPointOutput {

    @ApiModelProperty(value = "主键id", example = "0")
    private Integer id;

    @ApiModelProperty(value = "巡检点名称")
    private String name;

    @ApiModelProperty(value = "巡检项目名称")
    private String projectName;

    @ApiModelProperty(value = "巡检事项列表")
    private List<InspectionItemOutput> itemList;
}
