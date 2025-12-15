package qrsoft.information.dto.page;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName InspectionPlanPage
 * @Description
 * @Author zh
 * @Date 2021/4/8 17:37
 */

@Data
public class InspectionPlanPage {

    @ApiModelProperty(value = "巡检计划名称")
    private String planName;

    @ApiModelProperty(value = "开始日期",example = "2021-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date beginDate;

    @ApiModelProperty(value = "结束日期",example = "2021-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date endDate;

    @ApiModelProperty(value = "分页查询page", example = "1")
    private Integer page = 1;

    @ApiModelProperty(value = "分页查询limit", example = "10")
    private Integer limit = 10;
}
