package qrsoft.information.service;

import qrsoft.information.dto.output.SysAuthAssignOutput;

public interface ISysAuthService {

	/**
	 * 角色关联权限获取:角色对应的权限列表和全部权限树
	 *
	 * @param role 角色id
	 * @return 角色对应的权限列表和全部权限树
	 */
	SysAuthAssignOutput getAuthByRole(Integer role);
}
