package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class StatisticsLossOutput {

	@ApiModelProperty(value = "是否使用类型查询，0：是 1：否")
	private Integer haveType;

	@ApiModelProperty("类型查询结果")
	private List<StatisticsLossTypeOutput> typeList;

	@ApiModelProperty("非类型查询结果")
	private List<StatisticsLossNonTypeOutput> nonTypeList;
}
