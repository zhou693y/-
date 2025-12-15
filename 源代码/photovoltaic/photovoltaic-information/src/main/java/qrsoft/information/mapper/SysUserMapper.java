package qrsoft.information.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import qrsoft.common.entity.SysUser;

@Repository
public interface SysUserMapper extends BaseMapper<SysUser> {

	/**
	 * 根据用户名获取用户登录信息
	 *
	 * @param name 用户名
	 * @return 用户信息
	 */
	@Select("select id,name,password from sys_user where name = #{name} and del_flag = 0")
	SysUser getByName(String name);

	/**
	 * 根据用户id获取用户简略信息
	 *
	 * @param id 用户id
	 * @return 用户简略信息
	 */
	@Select("select id,no,name,true_name,phone,e_mail from sys_user where id = #{id}")
	SysUser getSimpleById(Integer id);

	/**
	 * 根据用户名统计用户数量
	 *
	 * @param name 用户名
	 * @return 用户数量
	 */
	@Select("select count(1) from sys_user where name = #{name} and del_flag = 0")
	Integer countByName(String name);

	/**
	 * 根据用户id删除用户的角色
	 *
	 * @param user 用户id
	 */
	@Delete("delete from sys_user_role where user = #{user}")
	void deleteRole(Integer user);

	/**
	 * 根据用户id关联角色
	 *
	 * @param str 用户,角色
	 */
	@Insert("insert into sys_user_role (user, role) values ${str}")
	void assignRole(String str);
}
