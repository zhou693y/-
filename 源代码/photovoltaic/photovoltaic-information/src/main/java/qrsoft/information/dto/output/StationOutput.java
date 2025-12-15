package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import qrsoft.common.entity.Station;

import java.util.Date;

@EqualsAndHashCode(callSuper = true)
@Data
public class StationOutput extends StationSimpleOutput {

	@ApiModelProperty("电站编号")
	private String no;

	@ApiModelProperty(value = "并网时间")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date netTime;

	@ApiModelProperty(value = "并网接入等级", example = "0")
	private Integer joinLevel;

	@ApiModelProperty("电站经度")
	private Double lon;

	@ApiModelProperty("电站纬度")
	private Double lat;

	@ApiModelProperty(value = "电站负责人", example = "0")
	private Integer stationPerson;

	@ApiModelProperty("电站负责人简略信息")
	private SysUserSimpleOutput stationPersonObj;

	@ApiModelProperty("电站施工负责人")
	private String constructionPerson;

	@ApiModelProperty("电站设计负责人")
	private String designPerson;

	@ApiModelProperty(value = "省", example = "0")
	private Integer provinceId;

	@ApiModelProperty("省信息")
	private ProvinceOutput province;

	@ApiModelProperty(value = "市", example = "0")
	private Integer cityId;

	@ApiModelProperty("市信息")
	private CityOutput city;

	@ApiModelProperty(value = "区县", example = "0")
	private Integer areaId;

	@ApiModelProperty("区县信息")
	private AreaOutput area;

	@ApiModelProperty("具体地址")
	private String address;

	@ApiModelProperty(value = "售电方式[0：全额上网  1：自发自用  2：余电上网]", example = "0")
	private Integer saleType;

	@ApiModelProperty(value = "建设周期", example = "0")
	private Integer buildCycle;

	@ApiModelProperty("电站概况")
	private String stationDesc;

	@ApiModelProperty("组件信息")
	private String componentInfo;

	@ApiModelProperty("电站图片")
	private String photoPath;

	@ApiModelProperty("模拟系统效率")
	private Double efficiency;

	@ApiModelProperty("预计年均辐照值")
	private Double avgRadio;

	@ApiModelProperty("协议效能比")
	private Double protocolPr;

	@ApiModelProperty(value = "电站合同时间")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date contractTime;

	@ApiModelProperty("年度合同发电量")
	private Double contractPower;

	public static StationOutput entityToOutput(Station station) {
		StationOutput output = new StationOutput();
		output.setId(station.getId());
		output.setName(station.getName());
		output.setShortName(station.getShortName());
		output.setOwn(station.getOwn());
		output.setNo(station.getNo());
		output.setMaintainPerson(station.getMaintainPerson());
		output.setType(station.getType());
		output.setStatus(station.getStatus());
		output.setInstallCapacity(station.getInstallCapacity());
		output.setNetTime(station.getNetTime());
		output.setJoinLevel(station.getJoinLevel());
		output.setLat(station.getLat());
		output.setLon(station.getLon());
		output.setProvinceId(station.getProvinceId());
		output.setCityId(station.getCityId());
		output.setAreaId(station.getAreaId());
		output.setAddress(station.getAddress());
		output.setSaleType(station.getSaleType());
		output.setStationPerson(station.getStationPerson());
		output.setConstructionPerson(station.getConstructionPerson());
		output.setDesignPerson(station.getDesignPerson());
		output.setBuildCycle(station.getBuildCycle());
		output.setStationDesc(station.getStationDesc());
		output.setComponentInfo(station.getComponentInfo());
		output.setPhotoPath(station.getPhotoPath());
		output.setEfficiency(station.getEfficiency());
		output.setAvgRadio(station.getAvgRadio());
		output.setProtocolPr(station.getProtocolPr());
		output.setContractTime(station.getContractTime());
		output.setContractPower(station.getContractPower());
		return output;
	}
}
