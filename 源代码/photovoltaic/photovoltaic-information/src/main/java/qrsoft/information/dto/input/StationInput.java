package qrsoft.information.dto.input;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.Station;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
public class StationInput {

	@ApiModelProperty(value = "主键id", example = "0", required = true)
	@NotNull(message = "电站信息唯一，只能修改")
	private Integer id;

	@ApiModelProperty(value = "电站编号", required = true)
	@NotBlank(message = "电站编号不能为空")
	private String no;

	@ApiModelProperty(value = "电站名称", required = true)
	@NotBlank(message = "电站名称不能为空")
	private String name;

	@ApiModelProperty("电站简称")
	private String shortName;

	@ApiModelProperty(value = "电站类型[0：分布式电站  1：地面式电站  2：大棚电站]", example = "0")
	private Integer type;

	@ApiModelProperty(value = "电站状态[0：运行中  1：建设中  2：未开工  3：维修中]", example = "0", required = true)
	@NotNull(message = "电站状态不能为空")
	private Integer status;

	@ApiModelProperty(value = "电站业主")
	private String own;

	@ApiModelProperty(value = "并网时间", required = true)
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@NotNull(message = "并网时间不能为空")
	private Date netTime;

	@ApiModelProperty(value = "并网接入等级", example = "0")
	private Integer joinLevel;

	@ApiModelProperty("电站经度")
	private Double lon;

	@ApiModelProperty("电站纬度")
	private Double lat;

	@ApiModelProperty(value = "运维负责人", example = "0")
	private Integer maintainPerson;

	@ApiModelProperty(value = "电站负责人", example = "0")
	private Integer stationPerson;

	@ApiModelProperty("电站施工负责人")
	private String constructionPerson;

	@ApiModelProperty("电站设计负责人")
	private String designPerson;

	@ApiModelProperty(value = "省", example = "0")
	private Integer provinceId;

	@ApiModelProperty(value = "市", example = "0")
	private Integer cityId;

	@ApiModelProperty(value = "区县", example = "0")
	private Integer areaId;

	@ApiModelProperty("具体地址")
	private String address;

	@ApiModelProperty(value = "售电方式[0：全额上网  1：自发自用  2：余电上网]", example = "0")
	private Integer saleType;

	@ApiModelProperty(value = "建设周期", example = "0")
	private Integer buildCycle;

	@ApiModelProperty(value = "装机容量", required = true)
	@NotNull(message = "装机容量不能为空")
	private Double installCapacity;

	@ApiModelProperty("电站概况")
	private String stationDesc;

	@ApiModelProperty("组件信息")
	private String componentInfo;

	@ApiModelProperty("电站图片")
	private String photoPath;

	/**
	 * 入参转实体类
	 *
	 * @param station 实体类
	 * @param input   入参
	 */
	public static void inputToEntity(Station station, StationInput input) {
		station.setNo(input.getNo());
		station.setName(input.getName());
		station.setShortName(input.getShortName());
		station.setType(input.getType());
		station.setStatus(input.getStatus());
		station.setOwn(input.getOwn());
		station.setNetTime(input.getNetTime());
		station.setJoinLevel(input.getJoinLevel());
		station.setLon(input.getLon());
		station.setLat(input.getLat());
		station.setConstructionPerson(input.getConstructionPerson());
		station.setStationPerson(input.getStationPerson());
		station.setMaintainPerson(input.getMaintainPerson());
		station.setDesignPerson(input.getDesignPerson());
		station.setProvinceId(input.getProvinceId());
		station.setCityId(input.getCityId());
		station.setAreaId(input.getAreaId());
		station.setAddress(input.getAddress());
		station.setSaleType(input.getSaleType());
		station.setBuildCycle(input.getBuildCycle());
		station.setInstallCapacity(input.getInstallCapacity());
		station.setStationDesc(input.getStationDesc());
		station.setComponentInfo(input.getComponentInfo());
		station.setPhotoPath(input.getPhotoPath());
	}
}
