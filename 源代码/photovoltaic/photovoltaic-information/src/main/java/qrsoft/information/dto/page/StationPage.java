package qrsoft.information.dto.page;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class StationPage {

	@ApiModelProperty(value = "电站名称")
	private String name;

	@ApiModelProperty(value = "电站类型[0：分布式电站  1：地面式电站  2：大棚电站]", example = "0")
	private Integer type;

	@ApiModelProperty(value = "电站状态[0：运行中  1：建设中  2：未开工  3：维修中]", example = "0")
	private Integer status;

	@ApiModelProperty(value = "业主单位")
	private String own;

	@ApiModelProperty(value = "运维负责人")
	private String maintainPerson;

	@ApiModelProperty(value = "分页查询page", example = "1")
	private Integer page = 1;

	@ApiModelProperty(value = "分页查询limit", example = "10")
	private Integer limit = 10;
}
