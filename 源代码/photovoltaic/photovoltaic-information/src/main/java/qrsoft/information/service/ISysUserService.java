package qrsoft.information.service;

import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.ChangePassword;
import qrsoft.information.dto.input.SysUserInput;
import qrsoft.information.dto.input.SysUserRole;
import qrsoft.information.dto.output.SysUserOutput;
import qrsoft.information.dto.output.SysUserSimpleOutput;
import qrsoft.information.dto.page.SysUserPage;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

public interface ISysUserService {

	/**
	 * 用户数据保存/修改
	 *
	 * @param input 用户数据
	 */
	void saveOrUpdate(SysUserInput input);

	/**
	 * 用户信息分页查询
	 *
	 * @param input 查询参数
	 * @return 用户分页查询结果
	 */
	ResultPage<SysUserSimpleOutput> pageByParam(SysUserPage input);

	/**
	 * 获取用户详情
	 *
	 * @param id 用户id
	 * @return 用户详情
	 */
	SysUserOutput detail(Integer id);

	/**
	 * 删除用户
	 *
	 * @param id 用户id
	 */
	void delete(Integer id);

	/**
	 * 修改密码
	 *
	 * @param input   密码修改数据
	 * @param request 请求信息
	 */
	void changePassword(ChangePassword input, HttpServletRequest request);

	/**
	 * 用户退出
	 *
	 * @param request 请求信息
	 */
	void loginOut(HttpServletRequest request);

	/**
	 * 用户分配角色
	 *
	 * @param input 用户角色信息
	 */
	void assignRole(SysUserRole input);

	/**
	 * 获取用户列表
	 *
	 * @return 用户简略信息列表
	 */
	List<SysUserSimpleOutput> userList();
}
