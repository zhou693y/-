package qrsoft.information.dto.output;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import qrsoft.common.entity.SysUser;

@EqualsAndHashCode(callSuper = true)
@Data
public class SysUserOutput extends SysUserSimpleOutput {

	@ApiModelProperty(value = "用户类型（0：普通用户    1：管理员）", example = "0")
	private Integer type;

	@ApiModelProperty(value = "备注")
	private String memo;

	/**
	 * 用户实体转用户详情出参
	 *
	 * @param user 用户实体
	 * @return 用户详情出参
	 */
	public static SysUserOutput entityToOutput(SysUser user) {
		SysUserOutput output = new SysUserOutput();
		output.setId(user.getId());
		output.setNo(user.getNo());
		output.setName(user.getName());
		output.setTrueName(user.getTrueName());
		output.setPhone(user.getPhone());
		output.setEMail(user.getEMail());
		output.setType(user.getType());
		output.setMemo(user.getMemo());
		return output;
	}
}
