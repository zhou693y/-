package qrsoft.information.dto.input;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.SysUser;

import javax.validation.constraints.NotBlank;

@Data
public class SysUserInput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty(value = "用户编号")
	private String no;

	@ApiModelProperty(value = "用户名", required = true)
	@NotBlank(message = "用户名不能为空")
	private String name;

	@ApiModelProperty(value = "用户密码")
	private String password;

	@ApiModelProperty(value = "姓名", required = true)
	@NotBlank(message = "姓名不能为空")
	private String trueName;

	@ApiModelProperty(value = "手机")
	private String phone;

	@ApiModelProperty(value = "邮箱")
	private String eMail;

	@ApiModelProperty(value = "用户类型（0：普通用户    1：管理员）", example = "0")
	private Integer type;

	@ApiModelProperty(value = "备注")
	private String memo;

	/**
	 * 保存/修改入参转实体类
	 *
	 * @param user  实体类
	 * @param input 入参
	 * @return 实体类
	 */
	public static SysUser inputToEntity(SysUser user, SysUserInput input) {
		if (user == null) user = new SysUser();
		user.setNo(input.getNo());
		user.setName(input.getName());
		user.setPhone(input.getPhone());
		user.setEMail(input.getEMail());
		user.setTrueName(input.getTrueName());
		user.setType(input.getType());
		user.setMemo(input.getMemo());
		return user;
	}
}
