package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @ClassName MeterOutput
 * @Description
 * @Author zh
 * @Date 2021/4/13 11:30
 */

@Data
public class MeterOutput {

    @ApiModelProperty("电表名称")
    private String name;

    @ApiModelProperty("发电量")
    private Double dailyPower;

    @ApiModelProperty("采集时间")
    private String createTime;
}
