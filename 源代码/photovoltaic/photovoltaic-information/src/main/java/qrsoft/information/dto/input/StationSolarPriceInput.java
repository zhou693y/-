package qrsoft.information.dto.input;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.StationSolarPrice;

import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
public class StationSolarPriceInput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty(value = "电站id", example = "1", required = true)
	@NotNull(message = "所属电站不能为空")
	private Integer station;

	@ApiModelProperty(value = "电价设置", required = true)
	@NotNull(message = "电价设置不能为空")
	private Double price;

	@ApiModelProperty(value = "实施日期", required = true)
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@NotNull(message = "实施日期不能为空")
	private Date beginDate;

	@ApiModelProperty("备注")
	private String memo;

	/**
	 * 电价入参转电价实体类
	 *
	 * @param price 电价实体类
	 * @param input 电价入参
	 */
	public static void inputToEntity(StationSolarPrice price, StationSolarPriceInput input) {
		price.setStation(input.getStation());
		price.setPrice(input.getPrice());
		price.setBeginDate(input.getBeginDate());
		price.setMemo(input.getMemo());
		if (input.getId() == null) price.setCreateTime(new Date());
	}
}
