package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName InspectionPlanOutput
 * @Description
 * @Author zh
 * @Date 2021/4/8 19:01
 */

@Data
public class InspectionPlanOutput {

    @ApiModelProperty(value = "巡检计划id")
    private Integer id;

    @ApiModelProperty(value = "巡检计划名称")
    private String name;

    @ApiModelProperty(value = "巡检开始日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date beginDate;

    @ApiModelProperty(value = "巡检结束日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date endDate;
}
