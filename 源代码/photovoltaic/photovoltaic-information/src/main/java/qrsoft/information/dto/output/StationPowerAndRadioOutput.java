package qrsoft.information.dto.output;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.Data;
import qrsoft.common.constant.BaseConstant;
import qrsoft.common.entity.KWhStation;
import qrsoft.common.entity.Weather;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Created by Young on 2021/4/25
 */
@Data
public class StationPowerAndRadioOutput {
    /**
     * 电站id
     */
    @ApiModelProperty("电站id")
    private Integer station = BaseConstant.STATION;

    /**
     * 辐照值
     */
    @ApiModelProperty("辐照值")
    private Double radiation;

    /**
     * 发电效率
     */
    @ApiModelProperty("发电效率")
    private Double powerRatio;

    /**
     * 日期
     */
    @ApiModelProperty("日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date powerDate;

    /**
     * 日统计发电量
     */
    @ApiModelProperty("日统计发电量")
    private Double kwh;

    public static StationPowerAndRadioOutput entityToOutput(KWhStation kWhStation) {
        StationPowerAndRadioOutput output = new StationPowerAndRadioOutput();

        output.setStation(kWhStation.getStation());
        output.setRadiation(new BigDecimal(kWhStation.getRadiation()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
        output.setPowerRatio(new BigDecimal(kWhStation.getPowerRatio()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
        output.setKwh(new BigDecimal(kWhStation.getKwh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
        output.setPowerDate(kWhStation.getPowerDate());


        return output;

    }
}
