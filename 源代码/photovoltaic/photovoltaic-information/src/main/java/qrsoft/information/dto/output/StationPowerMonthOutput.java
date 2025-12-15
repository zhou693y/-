package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author Created by Young on 2021/4/26
 */
@Data
public class StationPowerMonthOutput {
    /**
     * 日期
     */
    @ApiModelProperty("日期")
    @JsonFormat(pattern = "yyyy-MM", timezone = "GMT+8")
    private Date powerDate;

    /**
     * 日统计发电量
     */
    @ApiModelProperty("日统计发电量")
    private Double kwh;
}
