package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.Province;

@Data
public class ProvinceOutput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty("省份编码")
	private String provinceCode;

	@ApiModelProperty("省份名称")
	private String province;

	/**
	 * 省信息实体转出参
	 *
	 * @param province 省信息实体
	 * @return 出参
	 */
	public static ProvinceOutput entityToOutput(Province province) {
		ProvinceOutput output = new ProvinceOutput();
		output.setId(province.getId());
		output.setProvinceCode(province.getProvinceCode());
		output.setProvince(province.getProvince());
		return output;
	}
}
