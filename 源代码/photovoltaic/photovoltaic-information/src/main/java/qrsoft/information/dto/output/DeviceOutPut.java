package qrsoft.information.dto.output;

import java.util.Date;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.Device;

/**
 * @ClassName DeviceOutPut
 * @Description 设备输出类
 * @Author HL
 */
@Data
public class DeviceOutPut {

	@ApiModelProperty(value = "主键id", example = "0", required = true)
	@NotNull(message = "电站信息唯一，只能修改")
	private Integer id;

	@ApiModelProperty(value = "设备编号", required = true)
	@NotBlank(message = "设备编号不能为空")
	private String no;

	@ApiModelProperty(value = "设备地址")
	private String deviceAddress;

	@ApiModelProperty(value = "设备类型", example = "0")
	private Integer type;

	@ApiModelProperty("设备名称")
	private String name;

	@ApiModelProperty(value = "设备厂家", example = "0")
	private Integer factory;

	@ApiModelProperty(value = "数据采集仪编号(关联自己采集仪ID)", example = "0")
	private Integer daiId;

	@ApiModelProperty("规格")
	private String specifications;

	@ApiModelProperty("型号")
	private String model;

	@ApiModelProperty(value = "到期时间", required = true)
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date endTime;

	@ApiModelProperty(value = "安装时间", required = true)
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date installTime;

	@ApiModelProperty("备注")
	private String memo;

	@ApiModelProperty(value = "设备厂家名称")
	private String factoryName;

	/**
	 * 实体类转返回值
	 *
	 * @param deviceFactory 实体类
	 * @return DeviceFactoryOutput
	 */
	public static DeviceOutPut entityToOutput(Device device) {
		DeviceOutPut output = new DeviceOutPut();
		output.setDaiId(device.getDaiId());
		output.setDeviceAddress(device.getDeviceAddress());
		output.setEndTime(device.getEndTime());
		output.setFactory(device.getFactory());
		output.setId(device.getId());
		output.setInstallTime(device.getInstallTime());
		output.setMemo(device.getMemo());
		output.setModel(device.getModel());
		output.setName(device.getName());
		output.setNo(device.getNo());
		output.setSpecifications(device.getSpecifications());
		output.setType(device.getType());
		output.setFactoryName(device.getFactoryName());
		return output;
	}

}
