package qrsoft.information.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import qrsoft.common.entity.SysAuth;

import java.util.List;

@Repository
public interface SysAuthMapper extends BaseMapper<SysAuth> {

	/**
	 * 根据用户id获取按钮权限
	 *
	 * @param user 用户id
	 * @return 按钮权限列表
	 */
	@Select("select sa.id,sa.name,sa.code,sa.parent_id from sys_auth sa left join sys_role_auth ra on sa.id = ra.auth " +
			"where sa.del_flag = 0 and sa.type = 0 and ra.role in " +
			"(select sr.id from sys_role sr join sys_user_role ur on sr.id = ur.role where sr.del_flag = 0 and ur.user = #{user})" +
			" order by sa.parent_id")
	List<SysAuth> getAuthByUser(Integer user);

	/**
	 * 根据用户id获取菜单权限
	 *
	 * @param user 用户id
	 * @return 菜单权限列表
	 */
	@Select("select sa.id,sa.name,sa.code,sa.parent_id,sa.menu_url,sa.menu_icon,sa.menu_order from sys_auth sa left join sys_role_auth ra on sa.id = ra.auth " +
			"where sa.del_flag = 0 and sa.type = 1 and ra.role in " +
			"(select sr.id from sys_role sr join sys_user_role ur on sr.id = ur.role where sr.del_flag = 0 and ur.user = #{user})" +
			" group by sa.id order by sa.menu_order")
	List<SysAuth> getMenuByUser(Integer user);

	/**
	 * 根据角色id获取全部的菜单/按钮权限
	 *
	 * @param role 角色id
	 * @return 菜单/按钮权限列表
	 */
	@Select("select sa.* from sys_auth sa left join sys_role_auth sra on sa.id = sra.auth " +
			"where sra.role = #{role} and sa.del_flag = 0")
	List<SysAuth> getAuthTypeByRole(Integer role);
}
