package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @ClassName InspectionItemOutput
 * @Description
 * @Author zh
 * @Date 2021/4/9 10:31
 */
@Data
public class InspectionItemOutput {

    @ApiModelProperty(value = "巡检内容")
    private String content;

    @ApiModelProperty(value = "巡检事项")
    private String item;
}
