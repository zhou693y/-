package qrsoft.information.dto.page;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName WorkOrderPage
 * @Description
 * @Author zh
 * @Date 2021/4/6 16:28
 */

@Data
public class WorkOrderPage {

    @ApiModelProperty("设备类型")
    private Integer deviceType;

    @ApiModelProperty("设备名称")
    private String deviceName;

    @ApiModelProperty("工单来源(0自动生成  1、手动生成)")
    private Integer type;

    @ApiModelProperty(value = "开始日期", example = "2021-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date beginDate;

    @ApiModelProperty(value = "结束日期", example = "2021-01-01")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date endDate;

    @ApiModelProperty("处理人员")
    private String userName;

    @ApiModelProperty("工单状态(1：新建 2、处理中  3、已解决  4、关闭)")
    private Integer status;

    @ApiModelProperty(value = "分页查询page", example = "1")
    private Integer page = 1;

    @ApiModelProperty(value = "分页查询limit", example = "10")
    private Integer limit = 10;

}
