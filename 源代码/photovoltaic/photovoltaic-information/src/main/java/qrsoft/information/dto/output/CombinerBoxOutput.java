package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.DataCombinerBox;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @ClassName CombinerBoxOutput
 * @Description
 * @Author zh
 * @Date 2021/4/13 11:30
 */
@Data
public class CombinerBoxOutput {

	/**
	 * 汇流箱名称
	 */
	@ApiModelProperty("汇流箱名称")
	private String name;

	/**
	 * 创建时间
	 */
	@ApiModelProperty("创建时间")
	private String createTime;

	/**
	 * 汇流箱输入值
	 */
	@ApiModelProperty("汇流箱输入值")
	private List<Double> combinerBoxIns;

	/**
	 * 汇流箱输出值
	 */
	@ApiModelProperty("汇流箱输出值")
	private Double combinerBox;

	public static CombinerBoxOutput entityToOutput(DataCombinerBox combinerBox) {
		CombinerBoxOutput output = new CombinerBoxOutput();
		output.setName(combinerBox.getName());
		output.setCreateTime(combinerBox.getCreateTime());
		output.setCombinerBox(BigDecimal.valueOf(Double.parseDouble(combinerBox.getCombinerBox())).
				setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
		output.setCombinerBoxIns(combinerBox.getCombinerBoxIns().parallelStream()
				.map(o -> BigDecimal.valueOf(Double.parseDouble(o)).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue())
				.collect(Collectors.toList()));
		return output;
	}
}
