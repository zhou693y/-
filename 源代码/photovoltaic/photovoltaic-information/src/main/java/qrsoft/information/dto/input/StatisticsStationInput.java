package qrsoft.information.dto.input;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
public class StatisticsStationInput {

	@ApiModelProperty(value = "查询类型(0:日 1:月)", example = "0", required = true)
	@NotNull(message = "查询类型不能为空")
	private Integer type = 0;

	@ApiModelProperty(value = "开始时间", required = true)
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@NotNull(message = "开始时间不能为空")
	private Date start;

	@ApiModelProperty(value = "结束时间", required = true)
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@NotNull(message = "结束时间不能为空")
	private Date end;
}
