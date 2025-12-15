package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.SysUser;

import java.util.Date;
import java.util.List;

/**
 * @ClassName InspectionPlanDetailOutput
 * @Description
 * @Author zh
 * @Date 2021/4/9 10:14
 */

@Data
public class InspectionPlanDetailOutput {

    @ApiModelProperty(value = "巡检计划名称")
    private String name;

    @ApiModelProperty(value = "计划开始日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date beginDate;

    @ApiModelProperty(value = "计划结束日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date endDate;

    @ApiModelProperty(value = "巡检间隔")
    private Integer intervals;

    @ApiModelProperty(value = "巡检时长")
    private Integer duration;

    @ApiModelProperty(value = "巡检点")
    private List<InspectionPointOutput> pointList;

    @ApiModelProperty(value = "巡检人员")
    private List<SysUser> userList;

    @ApiModelProperty(value = "备注")
    private String memo;
}
