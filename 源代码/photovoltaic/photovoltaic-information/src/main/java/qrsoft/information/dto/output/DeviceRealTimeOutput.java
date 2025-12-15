package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @ClassName DeviceRealTimeOutput
 * @Description
 * @Author zh
 * @Date 2021/4/13 11:31
 */
@Data
public class DeviceRealTimeOutput {

    @ApiModelProperty("设备名称")
    private String name;

    @ApiModelProperty("发电量")
    private Double value;

    @ApiModelProperty("日期")
    private String date;

}
