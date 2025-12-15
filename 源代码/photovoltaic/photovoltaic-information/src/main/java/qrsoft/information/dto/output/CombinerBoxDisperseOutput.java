package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class CombinerBoxDisperseOutput {

	@ApiModelProperty("日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date time;

	@ApiModelProperty("结果数据")
	private List<CombinerBoxDisperseData> dataList;
}
