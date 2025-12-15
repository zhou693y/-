package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.StationSolarPrice;

import java.util.Date;

@Data
public class StationSolarPriceOutput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty(value = "电站id", example = "1")
	private Integer station;

	@ApiModelProperty("电站简略信息")
	private StationSimpleOutput stationObj;

	@ApiModelProperty("电价设置")
	private Double price;

	@ApiModelProperty("实施日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date beginDate;

	@ApiModelProperty("备注")
	private String memo;

	/**
	 * 电站电价实体转电站电价出参
	 *
	 * @param price 电站电价实体
	 * @return 电价出参
	 */
	public static StationSolarPriceOutput entityToOutput(StationSolarPrice price) {
		StationSolarPriceOutput output = new StationSolarPriceOutput();
		output.setId(price.getId());
		output.setStation(price.getStation());
		output.setPrice(price.getPrice());
		output.setBeginDate(price.getBeginDate());
		output.setMemo(price.getMemo());
		return output;
	}
}
