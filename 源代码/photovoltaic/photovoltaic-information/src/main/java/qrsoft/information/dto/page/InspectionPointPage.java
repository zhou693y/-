package qrsoft.information.dto.page;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName InspectionPointPage
 * @Description
 * @Author zh
 * @Date 2021/4/8 17:36
 */

@Data
public class InspectionPointPage {

    @ApiModelProperty(value = "巡检项目", example = "0")
    private Integer project;

    @ApiModelProperty(value = "巡检点名称")
    private String pointName;

    @ApiModelProperty(value = "分页查询page", example = "1")
    private Integer page = 1;

    @ApiModelProperty(value = "分页查询limit", example = "10")
    private Integer limit = 10;
}
