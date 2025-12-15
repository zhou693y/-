package qrsoft.information.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import qrsoft.common.entity.SysRole;

import java.util.List;

@Repository
public interface SysRoleMapper extends BaseMapper<SysRole> {

	/**
	 * 根据角色名统计数量
	 *
	 * @param name 角色名称
	 * @return 角色数量
	 */
	@Select("select count(1) from sys_role where name = #{name} and del_flag = 0")
	Integer countByName(String name);

	/**
	 * 根据角色id删除用户拥有的该角色
	 *
	 * @param role 角色id
	 */
	@Delete("delete from sys_user_role where role = #{role}")
	void deleteUser(Integer role);

	/**
	 * 根据角色id删除角色的权限
	 *
	 * @param role 角色id
	 */
	@Delete("delete from sys_role_auth where role = #{role}")
	void deleteAuth(Integer role);

	/**
	 * 根据角色id关联权限
	 *
	 * @param str 角色,权限
	 */
	@Insert("insert into sys_role_auth (role, auth) values ${str}")
	void assignAuth(String str);

	/**
	 * 根据用户id获取用户拥有的角色
	 *
	 * @param user 用户id
	 * @return 用户拥有的角色
	 */
	@Select("select sr.* from sys_role sr left join sys_user_role sur on sr.id = sur.role " +
			"where sur.user = #{user} and sr.del_flag = 0")
	List<SysRole> getRoleByUser(Integer user);
}
