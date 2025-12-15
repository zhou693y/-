package qrsoft.information.dto.page;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class StationContractPage {

	@ApiModelProperty("合同开始日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date beginDate;

	@ApiModelProperty("合同结束日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date endDate;

	@ApiModelProperty(value = "分页查询page", example = "1")
	private Integer page = 1;

	@ApiModelProperty(value = "分页查询limit", example = "10")
	private Integer limit = 10;
}
