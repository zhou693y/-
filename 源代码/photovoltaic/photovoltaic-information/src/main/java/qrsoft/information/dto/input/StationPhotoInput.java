package qrsoft.information.dto.input;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class StationPhotoInput {

	@ApiModelProperty(value = "电站id", example = "1")
	@NotNull(message = "电站id不能为空")
	private Integer station;

	@ApiModelProperty("电站图片路径")
	@NotBlank(message = "电站图片路径不能为空")
	private String photo;
}
