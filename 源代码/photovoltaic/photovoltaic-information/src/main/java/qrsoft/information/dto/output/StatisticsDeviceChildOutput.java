package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class StatisticsDeviceChildOutput {

	@ApiModelProperty("电站发电日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date powerDateDay;

	@ApiModelProperty("电站发电月份")
	@JsonFormat(pattern = "yyyy-MM", timezone = "GMT+8")
	private Date powerDateMonth;

	@ApiModelProperty("发电量")
	private Double kwh;
}
