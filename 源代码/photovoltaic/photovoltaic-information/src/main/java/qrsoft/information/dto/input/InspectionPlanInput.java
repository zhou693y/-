package qrsoft.information.dto.input;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

/**
 * @ClassName InspectionPlanInput
 * @Description
 * @Author zh
 * @Date 2021/4/8 17:23
 */

@Data
public class InspectionPlanInput {

    @ApiModelProperty(value = "主键id", required = true)
    private Integer id;

    @ApiModelProperty(value = "巡检计划名称", required = true)
    @NotBlank(message = "巡检计划名称不能为空")
    private String name;

    @ApiModelProperty(value = "计划开始日期", required = true, example = "2021-01-01")
    @NotNull(message = "计划开始日期不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date beginDate;

    @ApiModelProperty(value = "计划结束日期", required = true, example = "2021-01-01")
    @NotNull(message = "计划结束日期不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date endDate;

    @ApiModelProperty(value = "巡检间隔", required = true)
    @NotNull(message = "巡检间隔不能为空")
    private Integer intervals;

    @ApiModelProperty(value = "巡检时长", required = true)
    @NotNull(message = "巡检时长不能为空")
    private Integer duration;

    @ApiModelProperty(value = "巡检点", required = true)
    @NotNull(message = "巡检点不能为空")
    private List<Integer> pointList;

    @ApiModelProperty(value = "巡检人员", required = true)
    @NotNull(message = "巡检人员不能为空")
    private List<Integer> userList;

    @ApiModelProperty(value = "备注")
    private String memo;
}
