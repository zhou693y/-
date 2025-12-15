package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.KWhStation;

@Data
public class KWhStationSimpleOutput {

	@ApiModelProperty("辐照值")
	private Double radiation;

	@ApiModelProperty("发电效率")
	private Double powerRatio;

	@ApiModelProperty("日统计发电量")
	private Double kwh;

	/**
	 * 实体类转简略出参
	 *
	 * @param kWhStation 实体类
	 * @return 简略出参
	 */
	public static KWhStationSimpleOutput entityToOutput(KWhStation kWhStation) {
		KWhStationSimpleOutput output = new KWhStationSimpleOutput();
		output.setRadiation(kWhStation.getRadiation());
		output.setPowerRatio(kWhStation.getPowerRatio());
		output.setKwh(kWhStation.getKwh());
		return output;
	}
}
