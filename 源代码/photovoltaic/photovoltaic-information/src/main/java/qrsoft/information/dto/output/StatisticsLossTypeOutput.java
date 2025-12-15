package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.LossKWh;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Data
public class StatisticsLossTypeOutput {

	@ApiModelProperty("日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date lossDate;

	@ApiModelProperty("损失发电量")
	private Double lossKwh;

	/**
	 * 损失发电量转统计返回
	 *
	 * @param map 损失发电量
	 * @return 统计返回
	 */
	public static List<StatisticsLossTypeOutput> entityToOutput(Map<Date, List<LossKWh>> map) {
		List<StatisticsLossTypeOutput> list = new ArrayList<>();
		for (Map.Entry<Date, List<LossKWh>> entry : map.entrySet()) {
			StatisticsLossTypeOutput output = new StatisticsLossTypeOutput();
			output.setLossDate(entry.getKey());
			output.setLossKwh(entry.getValue().stream().mapToDouble(LossKWh::getLossKwh).sum());
			output.setLossKwh(BigDecimal.valueOf(output.getLossKwh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
			list.add(output);
		}
		return list;
	}
}
