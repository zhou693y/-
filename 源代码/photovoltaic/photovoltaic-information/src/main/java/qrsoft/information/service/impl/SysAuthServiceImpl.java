package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import qrsoft.common.entity.SysAuth;
import qrsoft.information.dto.output.SysAuthOutput;
import qrsoft.information.dto.output.SysAuthOrMenuOutput;
import qrsoft.information.dto.output.SysAuthAssignOutput;
import qrsoft.information.dto.output.SysMenuOutput;
import qrsoft.information.mapper.SysAuthMapper;
import qrsoft.information.service.ISysAuthService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SysAuthServiceImpl implements ISysAuthService {

	@Autowired
	private SysAuthMapper authMapper;

	//菜单
	private static final Integer MENU = 1;

	//按钮
	private static final Integer AUTH = 0;

	//菜单根节点
	private static final Integer ROOT = 0;

	/**
	 * 角色关联权限获取:角色对应的权限列表和全部权限树
	 *
	 * @param role 角色id
	 * @return 角色对应的权限列表和全部权限树
	 */
	@Override
	public SysAuthAssignOutput getAuthByRole(Integer role) {
		SysAuthAssignOutput output = new SysAuthAssignOutput();
		//获取全部权限树
		output.setMenuTree(authList());
		//获取角色对应的权限列表
		List<SysAuth> auths = authMapper.getAuthTypeByRole(role);
		output.setRoleMenuList(auths.stream().map(SysAuthOrMenuOutput::entityToAuthOrMenuOutPut).collect(Collectors.toList()));
		return output;
	}

	/**
	 * 获取全部权限树
	 *
	 * @return 全部权限树
	 */
	private List<SysMenuOutput> authList() {
		QueryWrapper<SysAuth> query = new QueryWrapper<>();
		List<SysAuth> auths = authMapper.selectList(query);
		//权限列表
		List<SysAuthOutput> authList = auths.stream().filter(o -> o.getType().equals(AUTH)).map(SysAuthOutput::authToAuthOut).collect(Collectors.toList());
		//菜单列表
		List<SysMenuOutput> menuList = auths.stream().filter(o -> o.getType().equals(MENU)).map(SysMenuOutput::entityToOutput).collect(Collectors.toList());
		//返回数据封装
		return authOfTree(authList, menuList);
	}

	/**
	 * 权限列表和菜单列表转成树形结构
	 *
	 * @param auths 权限列表
	 * @param menus 菜单列表
	 * @return 树形结构
	 */
	private List<SysMenuOutput> authOfTree(List<SysAuthOutput> auths, List<SysMenuOutput> menus) {
		//权限列表根据菜单分组
		Map<Integer, List<SysAuthOutput>> authMap = new HashMap<>();
		for (SysAuthOutput auth : auths) {
			boolean hasParent = authMap.containsKey(auth.getParentId());
			List<SysAuthOutput> list = hasParent ? authMap.get(auth.getParentId()) : new ArrayList<>();
			list.add(auth);
			authMap.put(auth.getParentId(), list);
		}
		//菜单列表根据父级id分组
		Map<Integer, List<SysMenuOutput>> menuMap = new HashMap<>();
		for (SysMenuOutput menu : menus) {
			//将菜单包含的按钮放入菜单
			menu.setAuthList(authMap.get(menu.getId()));
			//获取菜单的父级id，有则用父级id，没有则为根菜单
			int parentId = menu.getParentId() == null ? ROOT : menu.getParentId();
			boolean hasParent = menuMap.containsKey(parentId);
			List<SysMenuOutput> list = hasParent ? menuMap.get(parentId) : new ArrayList<>();
			list.add(menu);
			menuMap.put(parentId, list);
		}
		//获取根菜单
		List<SysMenuOutput> outputs = menuMap.get(ROOT);
		//根菜单放入对应的子级菜单
		for (SysMenuOutput output : outputs) output.setMenuList(menuOfTree(menuMap, output.getId()));
		return outputs;
	}

	/**
	 * 菜单列表形成树形结构
	 *
	 * @param map      菜单列表转换数据
	 * @param parentId 父级菜单id
	 * @return 菜单树形结构
	 */
	private List<SysMenuOutput> menuOfTree(Map<Integer, List<SysMenuOutput>> map, Integer parentId) {
		//获取本菜单的子菜单列表
		List<SysMenuOutput> outputs = map.get(parentId);
		//子菜单存在且不为空
		if (outputs != null && !outputs.isEmpty()) {
			//(递归)对子菜单进行树形处理
			for (SysMenuOutput output : outputs) output.setMenuList(menuOfTree(map, output.getId()));
		}
		return outputs;
	}
}
