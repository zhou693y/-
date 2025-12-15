package qrsoft.information.dto.output;

import javax.validation.constraints.NotBlank;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.DeviceFactory;

/**
 * @ClassName DeviceFactoryOutput
 * @Description 设备厂商输出类
 * @Author HL
 */
@Data
public class DeviceFactoryOutput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty(value = "设备名称")
	@NotBlank(message = "设备名称不能为空")
	private String name;

	@ApiModelProperty(value = "联系方式")
	private String phone;

	@ApiModelProperty(value = "联系人")
	private String person;

	@ApiModelProperty(value = "联系电话")
	private String personTel;

	@ApiModelProperty(value = "地址")
	private String address;

	@ApiModelProperty(value = "备注")
	private String memo;

	/**
	 * 实体类转返回值
	 *
	 * @param deviceFactory 实体类
	 * @return DeviceFactoryOutput
	 */
	public static DeviceFactoryOutput entityToOutput(DeviceFactory deviceFactory) {
		DeviceFactoryOutput output = new DeviceFactoryOutput();
		output.setAddress(deviceFactory.getAddress());
		output.setId(deviceFactory.getId());
		output.setMemo(deviceFactory.getMemo());
		output.setName(deviceFactory.getName());
		output.setPerson(deviceFactory.getPerson());
		output.setPersonTel(deviceFactory.getPersonTel());
		output.setPhone(deviceFactory.getPhone());
		return output;
	}

}
