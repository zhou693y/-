package qrsoft.information.dto.input;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.constant.BaseConstant;
import qrsoft.common.entity.LossKWh;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
public class LossKWhInput {

	@ApiModelProperty(value = "主键id", example = "0", required = true)
	@NotNull(message = "主键id不能为空")
	private Integer id;

	@ApiModelProperty(value = "损失类型(1：逆变器  2：电表  3：停电  4：计划  5：其他)", example = "0", required = true)
	@NotNull(message = "损失类型不能为空")
	private Integer lossType;

	@ApiModelProperty(value = "日期", required = true)
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@NotNull(message = "日期不能为空")
	private Date lossDate;

	@ApiModelProperty(value = "所属电站id", example = "1")
	private Integer station = BaseConstant.STATION;

	@ApiModelProperty(value = "损失发电量", example = "0", required = true)
	@NotNull(message = "损失发电量不能为空")
	private Double lossKwh;

	@ApiModelProperty(value = "描述", required = true)
	@NotBlank(message = "描述不能为空")
	private String lossDescription;

	@ApiModelProperty(value = "损失分类(0：自然损耗，1：故障停电)", example = "0", required = true)
	@NotNull(message = "损失分类不能为空")
	private Integer faultType;

	/**
	 * 入参转实体类
	 *
	 * @param input   入参
	 * @param lossKWh 实体类
	 */
	public static void inputToEntity(LossKWhInput input, LossKWh lossKWh) {
		lossKWh.setLossDescription(input.getLossDescription());
	}
}
