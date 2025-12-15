package qrsoft.information.dto.page;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class StationSolarPricePage {

	@ApiModelProperty(value = "所属电站")
	private String station;

	@ApiModelProperty("实施日期(开始)")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date start;

	@ApiModelProperty("实施日期(结束)")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date end;

	@ApiModelProperty(value = "分页查询page", example = "1")
	private Integer page = 1;

	@ApiModelProperty(value = "分页查询limit", example = "10")
	private Integer limit = 10;
}
