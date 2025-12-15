package qrsoft.information.dto.output;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.KWhInverter;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class KWhInverterOutput {

	@ApiModelProperty("主键id")
	private Integer id;

	@ApiModelProperty("日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date powerDate;

	@ApiModelProperty("日统计发电量")
	private Double kwh;

	@ApiModelProperty("逆变器名称")
	private String inverter;

	@ApiModelProperty("发电效率")
	private Double powerRatio;

	/**
	 * 逆变器离散率计算时逆变器发电数据实体类转出参
	 *
	 * @param o   逆变器发电数据
	 * @param kwh 电表发电数据
	 * @return 逆变器发电数据出参
	 */
	public static KWhInverterOutput entityToOutput(KWhInverter o, Double kwh) {
		KWhInverterOutput output = new KWhInverterOutput();
		output.setPowerDate(o.getPowerDate());
		output.setId(o.getId());
		output.setKwh(BigDecimal.valueOf(o.getKwh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
		output.setInverter(o.getInverter());
		output.setPowerRatio(BigDecimal.valueOf(kwh).multiply(BigDecimal.valueOf(100)).divide(BigDecimal.valueOf(o.getKwh()), 2, BigDecimal.ROUND_HALF_UP).doubleValue());
		output.setPowerRatio(BigDecimal.valueOf(output.getPowerRatio()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
		return output;
	}
}
