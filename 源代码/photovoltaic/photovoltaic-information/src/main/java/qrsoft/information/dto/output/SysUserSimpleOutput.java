package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.SysUser;

@Data
public class SysUserSimpleOutput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty(value = "用户编号")
	private String no;

	@ApiModelProperty(value = "用户名")
	private String name;

	@ApiModelProperty(value = "姓名")
	private String trueName;

	@ApiModelProperty(value = "手机")
	private String phone;

	@ApiModelProperty(value = "邮箱")
	private String eMail;

	/**
	 * 用户实体转简略信息
	 *
	 * @param user 用户实体
	 * @return 简略信息
	 */
	public static SysUserSimpleOutput entityToOutput(SysUser user) {
		SysUserSimpleOutput output = new SysUserSimpleOutput();
		output.setId(user.getId());
		output.setNo(user.getNo());
		output.setName(user.getName());
		output.setTrueName(user.getTrueName());
		output.setPhone(user.getPhone());
		output.setEMail(user.getEMail());
		return output;
	}
}
