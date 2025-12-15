package qrsoft.information.dto.input;

import javax.validation.constraints.NotBlank;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.DeviceFactory;
/**
 * @ClassName DeviceFactoryInput
 * @Description 设备厂商输入类
 * @Author HL
 */
@Data
public class DeviceFactoryInput {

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
	 * 保存/修改入参转实体类
	 *
	 * @param deviceFactory  实体类
	 * @param input 入参
	 * @return 实体类
	 */
	public static DeviceFactory inputToEntity(DeviceFactory deviceFactory, DeviceFactoryInput input) {
		if (deviceFactory == null)
			deviceFactory = new DeviceFactory();
		deviceFactory.setAddress(input.getAddress());
		deviceFactory.setMemo(input.getMemo());
		deviceFactory.setName(input.getName());
		deviceFactory.setPerson(input.getPerson());
		deviceFactory.setPersonTel(input.getPersonTel());
		deviceFactory.setPhone(input.getPhone());
		return deviceFactory;
	}

}
