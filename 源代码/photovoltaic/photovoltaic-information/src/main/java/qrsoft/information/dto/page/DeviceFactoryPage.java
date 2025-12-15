package qrsoft.information.dto.page;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
public class DeviceFactoryPage {
	
	@ApiModelProperty(value = "厂商名称")
	private String name;

	@ApiModelProperty(value = "联系人")
	private String person;
	
	@ApiModelProperty(value = "分页查询page", example = "1")
	private Integer page = 1;

	@ApiModelProperty(value = "分页查询limit", example = "10")
	private Integer limit = 10;

}
