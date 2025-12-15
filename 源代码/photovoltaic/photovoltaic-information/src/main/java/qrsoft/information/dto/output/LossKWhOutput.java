package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.LossKWh;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class LossKWhOutput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty(value = "损失类型(1：逆变器  2：电表  3：停电  4：计划  5：其他)", example = "0")
	private Integer lossType;

	@ApiModelProperty("日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date lossDate;

	@ApiModelProperty(value = "所属电站id", example = "1")
	private Integer station;

	@ApiModelProperty("电站简略信息")
	private StationSimpleOutput stationObj;

	@ApiModelProperty(value = "损失发电量", example = "0")
	private Double lossKwh;

	@ApiModelProperty("描述")
	private String lossDescription;

	@ApiModelProperty(value = "损失分类(0：自然损耗，1：故障停电)", example = "0")
	private Integer faultType;

	@ApiModelProperty(value = "电站发电量id", example = "0")
	private Integer kwhStation;

	@ApiModelProperty("电站发电量简略信息")
	private KWhStationSimpleOutput kwhStationObj;

	/**
	 * 实体类转返回参数
	 *
	 * @param lossKWh 实体类
	 * @return 返回参数
	 */
	public static LossKWhOutput entityToOutput(LossKWh lossKWh) {
		LossKWhOutput output = new LossKWhOutput();
		output.setId(lossKWh.getId());
		output.setKwhStation(lossKWh.getKwhStation());
		output.setLossDate(lossKWh.getLossDate());
		output.setLossKwh(BigDecimal.valueOf(lossKWh.getLossKwh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
		output.setLossType(lossKWh.getLossType());
		output.setFaultType(lossKWh.getFaultType());
		output.setStation(lossKWh.getStation());
		output.setLossDescription(lossKWh.getLossDescription());
		return output;
	}
}
