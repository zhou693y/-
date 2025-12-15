package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.DeviceType;

@Data
public class DeviceTypeOutput {

	@ApiModelProperty(value = "id", example = "0")
	private Integer id;

	@ApiModelProperty("设备类型名称")
	private String name;

	/**
	 * 设备类型实体类转设备类型出参
	 *
	 * @param entity 设备类型实体类
	 * @return 设备类型出参
	 */
	public static DeviceTypeOutput entityToOutput(DeviceType entity) {
		DeviceTypeOutput output = new DeviceTypeOutput();
		output.setId(entity.getId());
		output.setName(entity.getName());
		return output;
	}
}
