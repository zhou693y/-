package qrsoft.information.dto.page;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @ClassName ThresholdPage
 * @Description
 * @Author zh
 * @Date 2021/4/13 9:59
 */
@Data
public class ThresholdPage {

    @ApiModelProperty("分类（0：电站  1：汇流箱  2：逆变器  3：直流柜）")
    private Integer classification;

    @ApiModelProperty("类型（0：效能比  1：发电量 2:（汇流箱）电流/功率 3：效率 4:（直流柜）电流/功率）")
    private Integer type;

    @ApiModelProperty(value = "分页查询page", example = "1")
    private Integer page = 1;

    @ApiModelProperty(value = "分页查询limit", example = "10")
    private Integer limit = 10;
}
