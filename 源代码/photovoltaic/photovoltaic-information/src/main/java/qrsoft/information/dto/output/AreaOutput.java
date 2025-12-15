package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.Area;

@Data
public class AreaOutput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty("区县编码")
	private String areaCode;

	@ApiModelProperty("区县名称")
	private String area;

	@ApiModelProperty("地市编码")
	private String cityCode;

	/**
	 * 区县信息实体类转出参
	 *
	 * @param area 区县信息实体
	 * @return 出参
	 */
	public static AreaOutput entityToOutput(Area area) {
		AreaOutput output = new AreaOutput();
		output.setId(area.getId());
		output.setAreaCode(area.getAreaCode());
		output.setArea(area.getArea());
		output.setCityCode(area.getCityCode());
		return output;
	}
}
