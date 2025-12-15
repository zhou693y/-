package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.City;

@Data
public class CityOutput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty("地市编码")
	private String cityCode;

	@ApiModelProperty("地市名称")
	private String city;

	@ApiModelProperty("省份编码")
	private String provinceCode;

	/**
	 * 市信息实体类转出参
	 *
	 * @param city 市信息实体
	 * @return 出参
	 */
	public static CityOutput entityToOutput(City city) {
		CityOutput output = new CityOutput();
		output.setId(city.getId());
		output.setCityCode(city.getCityCode());
		output.setCity(city.getCity());
		output.setProvinceCode(city.getProvinceCode());
		return output;
	}
}
