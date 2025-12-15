package qrsoft.information.dto.input;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
public class CombinerBoxDisperseInput {

	@ApiModelProperty(value = "开始时间", required = true)
	@NotNull(message = "开始时间不能为空")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date start;

	@ApiModelProperty(value = "结束时间", required = true)
	@NotNull(message = "结束时间不能为空")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date end;
}
