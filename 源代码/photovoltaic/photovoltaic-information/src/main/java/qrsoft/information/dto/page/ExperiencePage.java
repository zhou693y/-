package qrsoft.information.dto.page;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ExperiencePage {

	@ApiModelProperty(value = "经验标题")
	private String title;

	@ApiModelProperty(value = "分页查询page", example = "1")
	private Integer page = 1;

	@ApiModelProperty(value = "分页查询limit", example = "10")
	private Integer limit = 10;

}
