package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import qrsoft.common.entity.SysRole;
import qrsoft.common.util.SQLUtil;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.SysRoleAuth;
import qrsoft.information.dto.input.SysRoleInput;
import qrsoft.information.dto.output.SysRoleAssignOutput;
import qrsoft.information.dto.output.SysRoleOutput;
import qrsoft.information.dto.page.SysRolePage;
import qrsoft.information.mapper.SysRoleMapper;
import qrsoft.information.service.ISysRoleService;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class SysRoleServiceImpl implements ISysRoleService {

	@Autowired
	private SysRoleMapper roleMapper;

	/**
	 * 角色数据保存/修改
	 *
	 * @param input 角色数据
	 */
	@Override
	@Transactional
	public void saveOrUpdate(SysRoleInput input) {
		//根据角色名统计数量
		Integer count = roleMapper.countByName(input.getName());
		//获取对应的实体
		SysRole role = input.getId() == null ? new SysRole() : roleMapper.selectById(input.getId());
		//修改时判断对应的数据是否存在
		if (input.getId() != null && role == null) throw new RuntimeException("角色不存在或已删除");
		//判断角色名称是否被占用
		if (input.getId() == null && count != 0) throw new RuntimeException("角色名称已使用");
		if (input.getId() != null && !role.getName().equals(input.getName()) && count != 0)
			throw new RuntimeException("角色名称已使用");
		//入参转实体类
		SysRoleInput.inputToEntity(role, input);
		//保存数据
		int i = input.getId() == null ? roleMapper.insert(role) : roleMapper.updateById(role);
		//验证保存是否成功
		if (i != 1) throw new RuntimeException("角色数据保存失败");
	}

	/**
	 * 角色信息分页查询
	 *
	 * @param input 查询参数
	 * @return 角色分页查询结果
	 */
	@Override
	public ResultPage<SysRoleOutput> pageByParam(SysRolePage input) {
		QueryWrapper<SysRole> query = new QueryWrapper<>();
		//查询条件
		if (StringUtils.isNotBlank(input.getName())) query.like("name", SQLUtil.filter(input.getName()));
		query.orderByDesc("id");
		//分页条件
		Page<SysRole> page = new Page<>(input.getPage(), input.getLimit());
		//查询结果
		Page<SysRole> rolePage = roleMapper.selectPage(page, query);
		//数据转换及返回值封装
		ResultPage<SysRoleOutput> outputs = new ResultPage<>(rolePage);
		List<SysRoleOutput> list = rolePage.getRecords().stream().map(SysRoleOutput::entityToOutput).collect(Collectors.toList());
		outputs.setList(list);
		return outputs;
	}

	/**
	 * 获取角色详情
	 *
	 * @param id 角色id
	 * @return SysRoleOutput
	 */
	@Override
	public SysRoleOutput detail(Integer id) {
		SysRole role = roleMapper.selectById(id);
		if (role == null) throw new RuntimeException("角色不存在或已删除");
		return SysRoleOutput.entityToOutput(role);
	}

	/**
	 * 删除角色
	 *
	 * @param id 角色id
	 */
	@Override
	@Transactional
	public void delete(Integer id) {
		int i = roleMapper.deleteById(id);
		if (i != 1) throw new RuntimeException("删除失败");
		//删除用户-角色
		roleMapper.deleteUser(id);
		//删除角色-权限
		roleMapper.deleteAuth(id);
	}

	/**
	 * 角色分配权限
	 *
	 * @param input 角色权限信息
	 */
	@Override
	@Transactional
	public void assignAuth(SysRoleAuth input) {
		//删除角色以前的权限
		roleMapper.deleteAuth(input.getRoleId());
		//角色关联信息的权限
		Set<Integer> set = input.getAuthIds();
		if (!set.isEmpty()) {
			StringBuilder builder = new StringBuilder();
			for (Integer auth : set)
				builder.append("(").append(input.getRoleId()).append(",").append(auth).append(")").append(",");
			String str = builder.deleteCharAt(builder.length() - 1).toString();
			//角色关联权限
			roleMapper.assignAuth(str);
		}
	}

	/**
	 * 用户关联角色获取：用户对应角色列表和全部角色列表
	 *
	 * @param user 用户id
	 * @return 用户拥有角色和全部角色
	 */
	@Override
	public SysRoleAssignOutput getRoleByUser(Integer user) {
		SysRoleAssignOutput output = new SysRoleAssignOutput();
		//获取全部的角色
		List<SysRole> allRole = roleMapper.selectList(new QueryWrapper<>());
		output.setAllRole(allRole.stream().map(SysRoleOutput::entityToOutput).collect(Collectors.toList()));
		//根据用户id获取用户拥有角色
		List<SysRole> userRole = roleMapper.getRoleByUser(user);
		output.setUserRole(userRole.stream().map(SysRoleOutput::entityToOutput).collect(Collectors.toList()));
		return output;
	}
}
