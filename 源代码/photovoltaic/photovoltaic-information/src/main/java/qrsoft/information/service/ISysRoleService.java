package qrsoft.information.service;

import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.SysRoleAuth;
import qrsoft.information.dto.input.SysRoleInput;
import qrsoft.information.dto.output.SysRoleAssignOutput;
import qrsoft.information.dto.output.SysRoleOutput;
import qrsoft.information.dto.page.SysRolePage;

public interface ISysRoleService {

	/**
	 * 角色数据保存/修改
	 *
	 * @param input 角色数据
	 */
	void saveOrUpdate(SysRoleInput input);

	/**
	 * 角色信息分页查询
	 *
	 * @param input 查询参数
	 * @return 角色分页查询结果
	 */
	ResultPage<SysRoleOutput> pageByParam(SysRolePage input);

	/**
	 * 获取角色详情
	 *
	 * @param id 角色id
	 * @return 角色详情
	 */
	SysRoleOutput detail(Integer id);

	/**
	 * 删除角色
	 *
	 * @param id 角色id
	 */
	void delete(Integer id);

	/**
	 * 角色分配权限
	 *
	 * @param input 角色权限信息
	 */
	void assignAuth(SysRoleAuth input);

	/**
	 * 用户关联角色获取：用户对应角色列表和全部角色列表
	 *
	 * @param user 用户id
	 * @return 用户拥有角色和全部角色
	 */
	SysRoleAssignOutput getRoleByUser(Integer user);
}
