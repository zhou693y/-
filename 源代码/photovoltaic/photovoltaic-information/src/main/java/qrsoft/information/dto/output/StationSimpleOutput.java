package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.Station;

@Data
public class StationSimpleOutput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty(value = "电站名称")
	private String name;

	@ApiModelProperty("电站简称")
	private String shortName;

	@ApiModelProperty(value = "电站类型[0：分布式电站  1：地面式电站  2：大棚电站]", example = "0")
	private Integer type;

	@ApiModelProperty(value = "电站状态[0：运行中  1：建设中  2：未开工  3：维修中]", example = "0")
	private Integer status;

	@ApiModelProperty(value = "电站业主")
	private String own;

	@ApiModelProperty(value = "运维负责人", example = "0")
	private Integer maintainPerson;

	@ApiModelProperty("运维负责人信息")
	private SysUserSimpleOutput maintainPersonObj;

	@ApiModelProperty(value = "装机容量")
	private Double installCapacity;

	public static StationSimpleOutput entityToOutput(Station station) {
		StationSimpleOutput output = new StationSimpleOutput();
		output.setId(station.getId());
		output.setName(station.getName());
		output.setShortName(station.getShortName());
		output.setType(station.getType());
		output.setStatus(station.getStatus());
		output.setOwn(station.getOwn());
		output.setMaintainPerson(output.getMaintainPerson());
		output.setInstallCapacity(station.getInstallCapacity());
		return output;
	}
}
