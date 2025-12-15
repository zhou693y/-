package qrsoft.information.dto.input;

import java.util.Date;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.Device;

/**
 * @ClassName DeviceInput
 * @Description 设备输入类
 * @Author HL
 */
@Data
public class DeviceInput {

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

	/**
	 * 保存/修改入参转实体类
	 *
	 * @param user  实体类
	 * @param input 入参
	 * @return 实体类
	 */
	public static Device inputToEntity(Device device, DeviceInput input) {
		if (device == null)
			device = new Device();
		device.setDaiId(input.getDaiId());
		device.setDeviceAddress(input.getDeviceAddress());
		device.setEndTime(input.getEndTime());
		device.setFactory(input.getFactory());
		device.setId(input.getId());
		device.setInstallTime(input.getInstallTime());
		device.setMemo(input.getMemo());
		device.setModel(input.getModel());
		device.setName(input.getName());
		device.setNo(input.getNo());
		device.setSpecifications(input.getSpecifications());
		device.setType(input.getType());
		return device;
	}

}
