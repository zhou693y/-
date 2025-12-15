package qrsoft.information.dto.input;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.PowerDataReport;

import javax.validation.constraints.NotNull;

@Data
public class PowerDataReportInput {

	@ApiModelProperty(value = "主键id", example = "1", required = true)
	@NotNull(message = "id不能为空")
	private Integer id;

	@ApiModelProperty("天气")
	private String weather;

	@ApiModelProperty("总结")
	private String summary;

	public static void inputToEntity(PowerDataReportInput input, PowerDataReport dataReport) {
		dataReport.setWeather(input.getWeather());
		dataReport.setSummary(input.getSummary());
	}
}
