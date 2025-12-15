package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName InverterOutput
 * @Description
 * @Author zh
 * @Date 2021/4/13 11:29
 */
@Data
public class InverterOutput {

    @ApiModelProperty("逆变器名称")
    private String name;

    @ApiModelProperty("日发电")
    private Double dailyPower;

    @ApiModelProperty("直流功率")
    private String dcPower;

    @ApiModelProperty("直流电压")
    private String dcVoltage;

    @ApiModelProperty("直流电流")
    private Double dc;

    @ApiModelProperty("采集时间")
    private String createTime;
}
