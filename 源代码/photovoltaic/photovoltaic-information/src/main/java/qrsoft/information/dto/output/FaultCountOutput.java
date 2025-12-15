package qrsoft.information.dto.output;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.constant.SparkConstant;
import qrsoft.common.entity.FaultCount;

/**
 * @author Created by Young on 2021/4/26
 */
@Data
public class FaultCountOutput {
    /**
     * 设备类型
     */
    @ApiModelProperty("设备类型")
    private String type;

    /**
     * 故障数量
     */
    @ApiModelProperty("故障数量")
    private int count;

    public static FaultCountOutput entityToOutput(FaultCount faultCount) {
        FaultCountOutput output = new FaultCountOutput();
        switch (faultCount.getType()) {
            case SparkConstant.COMBINER_BOX:
                output.setType("汇流箱");
                break;
            case SparkConstant.AMMETER:
                output.setType("电表");
                break;
            case SparkConstant.DC_CABINET:
                output.setType("直流柜");
                break;
            case SparkConstant.INVERTER:
                output.setType("逆变器");
                break;
            default:
                output.setType("未知设备");
                break;
        }
        output.setCount(faultCount.getCount());
        return output;
    }

}
