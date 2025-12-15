package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class PredictRealityOutput {

	@ApiModelProperty("日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date time;

	@ApiModelProperty("预计发电量")
	private Double predict;

	@ApiModelProperty("实际发电量")
	private Double reality;
}
