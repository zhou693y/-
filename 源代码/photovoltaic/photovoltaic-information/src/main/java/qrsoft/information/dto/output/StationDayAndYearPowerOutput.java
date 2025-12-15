package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Young on 2021/4/25
 */
@Data
public class StationDayAndYearPowerOutput {

	/**
	 * 今日发电量  单位 kW·h 查询赋值
	 */
	@ApiModelProperty("今日发电量")
	private Double dayKWh;

	/**
	 * 年发电量 单位  kW·h 查询赋值
	 */
	@ApiModelProperty("年发电量")
	private Double yearKWh;

	/**
	 * 日  二氧化碳减排量 单位  t    get方法计算 发电量*0.997
	 */
	@ApiModelProperty("日二氧化碳减排量")
	private Double dayReduceCO2;

	/**
	 * 日  节煤量 单位  t  get方法计算  发电量*0.4
	 */
	@ApiModelProperty("日节煤量")
	private Double dayReduceCoal;

	/**
	 * 年 二氧化碳减排量 单位  t   get方法计算  发电量*0.997
	 */
	@ApiModelProperty("年二氧化碳减排量")
	private Double yearReduceCO2;

	/**
	 * 年   节煤量 单位 t  get方法计算  发电量*0.4
	 */
	@ApiModelProperty("年节煤量")
	private Double yearReduceCoal;

}
