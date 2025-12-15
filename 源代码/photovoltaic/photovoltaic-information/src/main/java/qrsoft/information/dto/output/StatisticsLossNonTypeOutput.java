package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.LossKWh;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Data
public class StatisticsLossNonTypeOutput {

	@ApiModelProperty("损失类型，1：逆变器  2：电表  3：停电  4：计划  5：其他")
	private Integer lossType;

	@ApiModelProperty("损失发电量")
	private Double lossKwh;

	/**
	 * 损失发电量转统计返回
	 *
	 * @param map 损失发电量
	 * @return 统计返回
	 */
	public static List<StatisticsLossNonTypeOutput> entityToOutput(Map<Integer, List<LossKWh>> map) {
		List<StatisticsLossNonTypeOutput> list = new ArrayList<>();
		for (Map.Entry<Integer, List<LossKWh>> entry : map.entrySet()) {
			StatisticsLossNonTypeOutput output = new StatisticsLossNonTypeOutput();
			output.setLossType(entry.getKey());
			output.setLossKwh(entry.getValue().stream().mapToDouble(LossKWh::getLossKwh).sum());
			output.setLossKwh(BigDecimal.valueOf(output.getLossKwh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
			list.add(output);
		}
		return list;
	}
}
