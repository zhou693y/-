package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import qrsoft.common.constant.VerifyConstant;
import qrsoft.common.entity.SysUser;
import qrsoft.information.utils.LoginUtil;
import qrsoft.common.util.SQLUtil;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.ChangePassword;
import qrsoft.information.dto.input.SysUserInput;
import qrsoft.information.dto.input.SysUserRole;
import qrsoft.information.dto.output.SysUserOutput;
import qrsoft.information.dto.output.SysUserSimpleOutput;
import qrsoft.information.dto.page.SysUserPage;
import qrsoft.information.mapper.SysUserMapper;
import qrsoft.information.service.ISysUserService;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class SysUserServiceImpl implements ISysUserService {

	@Autowired
	private SysUserMapper userMapper;

	@Autowired
	private LoginUtil loginUtil;

	private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

	/**
	 * 用户数据保存/修改
	 *
	 * @param input 用户数据
	 */
	@Override
	@Transactional
	public void saveOrUpdate(SysUserInput input) {
		//用户名不能包含空格
		if (input.getName().contains(" ")) throw new RuntimeException("用户名不能包含空格");
		//保存时不能不设置密码
		if (input.getId() == null && StringUtils.isBlank(input.getPassword())) throw new RuntimeException("用户密码不能为空");
		//根据用户名统计数量
		Integer count = userMapper.countByName(input.getName());
		//手机号进行验证
		if (StringUtils.isNotBlank(input.getPhone())) {
			Pattern r = Pattern.compile(VerifyConstant.MOBILE);
			boolean contact = r.matcher(input.getPhone()).matches();
			if (!contact) throw new RuntimeException("用户手机号格式错误");
		}
		//邮箱验证
		if (StringUtils.isNotBlank(input.getEMail())) {
			Pattern r = Pattern.compile(VerifyConstant.EMAIL);
			boolean contact = r.matcher(input.getEMail()).matches();
			if (!contact) throw new RuntimeException("用户邮箱格式错误");
		}
		//密码验证
		if (StringUtils.isNotBlank(input.getPassword())) {
			Pattern r = Pattern.compile(VerifyConstant.PASSWORD);
			boolean contact = r.matcher(input.getPassword()).matches();
			if (!contact) throw new RuntimeException("密码必须为包含字母和数字的组合，不能使用特殊字符，长度在6-16之间");
		}
		if (input.getId() == null) {
			//验证用户名是否已经被使用
			if (count != 0) throw new RuntimeException("用户名已使用");
			//入参转实体类
			SysUser user = SysUserInput.inputToEntity(null, input);
			//设置密码
			user.setPassword(passwordEncoder.encode(input.getPassword()));
			//保存
			int i = userMapper.insert(user);
			if (i != 1) throw new RuntimeException("用户信息保存失败");
		} else {
			SysUser user = userMapper.selectById(input.getId());
			//验证用户是否存在
			if (user == null) throw new RuntimeException("用户不存在或已删除");
			//验证用户名是否已经被使用
			if (!input.getName().equals(user.getName()) && count != 0) throw new RuntimeException("用户名已使用");
			//入参转实体类
			user = SysUserInput.inputToEntity(user, input);
			//设置密码
			if (StringUtils.isNotBlank(input.getPassword()))
				user.setPassword(passwordEncoder.encode(input.getPassword()));
			//更新
			int i = userMapper.updateById(user);
			if (i != 1) throw new RuntimeException("用户信息更新失败");
		}
	}

	/**
	 * 用户信息分页查询
	 *
	 * @param input 查询参数
	 * @return 用户分页查询结果
	 */
	@Override
	public ResultPage<SysUserSimpleOutput> pageByParam(SysUserPage input) {
		QueryWrapper<SysUser> query = new QueryWrapper<>();
		//查询字段
		query.select("id", "no", "name", "true_name", "phone", "e_mail");
		//查询条件
		if (StringUtils.isNotBlank(input.getNo())) query.like("no", SQLUtil.filter(input.getNo()));
		if (StringUtils.isNotBlank(input.getName())) query.like("name", SQLUtil.filter(input.getName()));
		if (StringUtils.isNotBlank(input.getTrueName())) query.like("true_name", SQLUtil.filter(input.getTrueName()));
		if (StringUtils.isNotBlank(input.getPhone())) query.like("phone", SQLUtil.filter(input.getPhone()));
		if (StringUtils.isNotBlank(input.getEMail())) query.like("e_mail", SQLUtil.filter(input.getEMail()));
		query.orderByDesc("id");
		//分页条件
		Page<SysUser> page = new Page<>(input.getPage(), input.getLimit());
		//查询结果
		Page<SysUser> userPage = userMapper.selectPage(page, query);
		//类型转换
		ResultPage<SysUserSimpleOutput> outputs = new ResultPage<>(userPage);
		List<SysUserSimpleOutput> list = userPage.getRecords().stream().map(SysUserSimpleOutput::entityToOutput).collect(Collectors.toList());
		outputs.setList(list);
		return outputs;
	}

	/**
	 * 获取用户详情
	 *
	 * @param id 用户id
	 * @return 用户详情
	 */
	@Override
	public SysUserOutput detail(Integer id) {
		//获取用户信息
		SysUser user = userMapper.selectById(id);
		if (user == null) throw new RuntimeException("用户信息不存在或已删除");
		return SysUserOutput.entityToOutput(user);
	}

	/**
	 * 删除用户
	 *
	 * @param id 用户id
	 */
	@Override
	@Transactional
	public void delete(Integer id) {
		int i = userMapper.deleteById(id);
		if (i != 1) throw new RuntimeException("删除失败");
		//删除用户-角色关联
		userMapper.deleteRole(id);
		//删除token，强制退出
		loginUtil.delToken(id);
	}

	/**
	 * 修改密码
	 *
	 * @param input   密码修改数据
	 * @param request 请求信息
	 */
	@Override
	@Transactional
	public void changePassword(ChangePassword input, HttpServletRequest request) {
		//判断新密码和确认密码是否一致
		if (!input.getNewPassword().equals(input.getConfirmPassword())) throw new RuntimeException("新密码和确认密码不一致");
		//密码验证
		Pattern r = Pattern.compile(VerifyConstant.PASSWORD);
		boolean contact = r.matcher(input.getNewPassword()).matches();
		if (!contact) throw new RuntimeException("密码必须为包含字母和数字的组合，不能使用特殊字符，长度在6-16之间");
		//根据请求头的token解析出用户id
		Integer id = Integer.parseInt(loginUtil.getLoginUserId(request));
		SysUser user = userMapper.selectById(id);
		if (!passwordEncoder.matches(input.getOldPassword(), user.getPassword())) throw new RuntimeException("原密码不正确");
		//保存新的密码并强制用户登出
		user.setPassword(passwordEncoder.encode(input.getNewPassword()));
		userMapper.updateById(user);
		loginUtil.delToken(id);
	}

	/**
	 * 用户退出
	 *
	 * @param request 请求信息
	 */
	@Override
	public void loginOut(HttpServletRequest request) {
		//根据请求头的token解析出用户id
		String id = loginUtil.getLoginUserId(request);
		loginUtil.delToken(id);
	}

	/**
	 * 用户分配角色
	 *
	 * @param input 用户角色信息
	 */
	@Override
	@Transactional
	public void assignRole(SysUserRole input) {
		//删除用户以前的角色
		userMapper.deleteRole(input.getUserId());
		//用户关联信息的角色
		Set<Integer> set = input.getRoleIds();
		if (!set.isEmpty()) {
			StringBuilder builder = new StringBuilder();
			for (Integer role : set)
				builder.append("(").append(input.getUserId()).append(",").append(role).append(")").append(",");
			String str = builder.deleteCharAt(builder.length() - 1).toString();
			//用户关联角色
			userMapper.assignRole(str);
		}
	}

	/**
	 * 获取用户列表
	 *
	 * @return 用户简略信息列表
	 */
	@Override
	public List<SysUserSimpleOutput> userList() {
		QueryWrapper<SysUser> query = new QueryWrapper<>();
		//查询字段
		query.select("id", "no", "name", "true_name", "phone", "e_mail");
		List<SysUser> list = userMapper.selectList(query);
		return list.stream().map(SysUserSimpleOutput::entityToOutput).collect(Collectors.toList());
	}
}
