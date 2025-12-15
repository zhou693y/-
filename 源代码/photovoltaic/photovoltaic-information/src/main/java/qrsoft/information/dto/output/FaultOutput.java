package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.constant.BaseConstant;
import qrsoft.common.constant.SparkConstant;
import qrsoft.common.entity.Fault;
import qrsoft.common.entity.Station;

import java.util.Date;

@Data
public class FaultOutput {

	@ApiModelProperty("主键id")
	private Integer id;

	@ApiModelProperty("电站id")
	private Integer station;

	private StationSimpleOutput stationObj;

	@ApiModelProperty("设备名称")
	private String deviceName;

	@ApiModelProperty("设备类型")
	private Integer deviceType;

	@ApiModelProperty("故障描述")
	private String faultDesc;

	@ApiModelProperty("故障等级")
	private Integer faultLevel;

	@ApiModelProperty("故障时间")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date faultTime;

	/**
	 * 阈值异常记录实体类转出参
	 *
	 * @param fault   阈值异常记录实体类
	 * @param station 电站简略信息
	 * @return 阈值异常记录出参
	 */
	public static FaultOutput entityToOutput(Fault fault, Station station) {
		FaultOutput output = new FaultOutput();
		output.setId(fault.getId());
		output.setStation(fault.getStation());
		output.setStationObj(StationSimpleOutput.entityToOutput(station));
		output.setDeviceName(fault.getDeviceName());
		output.setFaultLevel(fault.getFaultLevel());
		output.setFaultTime(fault.getFaultTime());
		if (fault.getDeviceType().equals(SparkConstant.AMMETER)) output.setDeviceType(BaseConstant.DEVICE_AMMETER);
		else if (fault.getDeviceType().equals(SparkConstant.INVERTER))
			output.setDeviceType(BaseConstant.DEVICE_INVERTER);
		else if (fault.getDeviceType().equals(SparkConstant.DC_CABINET))
			output.setDeviceType(BaseConstant.DEVICE_DC_CABINET);
		else if (fault.getDeviceType().equals(SparkConstant.COMBINER_BOX))
			output.setDeviceType(BaseConstant.DEVICE_COMBINER_BOX);
		return output;
	}
}
