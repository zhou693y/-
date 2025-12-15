package qrsoft.information.filter;

import com.alibaba.fastjson.JSONObject;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.BoundSetOperations;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import qrsoft.common.entity.SysAuth;
import qrsoft.common.entity.SysUser;
import qrsoft.information.dto.vo.AuthAndMenu;
import qrsoft.information.dto.vo.TokenVO;
import qrsoft.information.dto.vo.WrappedResult;
import qrsoft.information.utils.TokenUtil;
import qrsoft.information.mapper.SysAuthMapper;

import javax.servlet.FilterChain;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;



/**
 * 登录拦截器,登录地址可以在SecurityConfig中配置
 */
public class TokenLoginFilter extends AbstractAuthenticationProcessingFilter {

	private final StringRedisTemplate redisTemplate;

	private final SysAuthMapper authMapper;

	public TokenLoginFilter(String url, AuthenticationManager authManager, StringRedisTemplate redisTemplate, SysAuthMapper authMapper) {
		super(new AntPathRequestMatcher(url));
		setAuthenticationManager(authManager);
		this.redisTemplate = redisTemplate;
		this.authMapper = authMapper;
	}

	/**
	 * 尝试认证（从request中取用户名和密码，生成认证实体）
	 */
	@Override
	public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException, IOException { //①
		String name = request.getParameter("name");
		String password = request.getParameter("password");
		if (StringUtils.isBlank(name) && StringUtils.isBlank(password)) {
			JSONObject jsonObject = JSONObject.parseObject(request.getInputStream(), JSONObject.class);
			if (jsonObject == null || jsonObject.isEmpty()) throw new BadCredentialsException("用户名或密码错误");
			name = jsonObject.getString("name");
			password = jsonObject.getString("password");
		}
		if (name.contains(" ")) throw new BadCredentialsException("用户名或密码错误");
		// 返回一个验证令牌
		return getAuthenticationManager().authenticate(new UsernamePasswordAuthenticationToken(name, password));
	}

	/**
	 * 认证成功返回统一格式的JSON
	 */
	@Override
	protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain, Authentication auth) throws IOException {//④
		//设置返回
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		//生成token
		try {
			if (auth.getDetails() instanceof SysUser) {
				SysUser user = (SysUser) auth.getDetails();
				Map<String, Object> payload = new HashMap<>();
				//token包含信息：用户id、用户名
				payload.put("id", user.getId());
				payload.put("name", auth.getName());
				String token = TokenUtil.genToken(payload);
				TokenVO tokenVO = new TokenVO();
				tokenVO.setName(auth.getName());
				tokenVO.setTrueName(user.getTrueName());
				tokenVO.setId(user.getId());
				tokenVO.setType(user.getType());
				Collection<? extends GrantedAuthority> authorities = auth.getAuthorities();
				List<String> authorityList = authorities.stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList());
				Map<String, List<AuthAndMenu>> authAndAuth = getAuthAndAuth(user, authorityList);
				tokenVO.setAuthList(authAndAuth.get("authList"));
				tokenVO.setMenuList(authAndAuth.get("menuList"));
				Boolean hasUser = redisTemplate.hasKey(user.getId().toString());
				if (hasUser != null && hasUser) {
					String userToken = redisTemplate.boundValueOps(user.getId().toString()).get();
					if (userToken != null) {
						Boolean hasToken = redisTemplate.hasKey(userToken);
						if (hasToken != null && hasToken) redisTemplate.delete(userToken);
					}
					redisTemplate.delete(user.getId().toString());
				}
				//存储用户对应token
				redisTemplate.boundValueOps(user.getId().toString()).set(token);
				//设置过期时间
				redisTemplate.expire(user.getId().toString(), TokenUtil.EXP_TIME, TimeUnit.MINUTES);
				if (authorityList.isEmpty()) authorityList.add("only menu");
				//存储token对应权限
				BoundSetOperations<String, String> setOperations = redisTemplate.boundSetOps(token);
				setOperations.add(authorityList.toArray(new String[]{}));
				redisTemplate.expire(token, TokenUtil.EXP_TIME, TimeUnit.MINUTES);
				response.setHeader("Authorization", token);
				// 解决：使用Tomcat作为服务器时，response.setHeader("Authorization", token)操作的token通过浏览器可以拿到，但程序拿不到
				response.addHeader("Access-Control-Expose-Headers", "Authorization");
				response.setStatus(HttpServletResponse.SC_OK);
				response.getWriter().print(JSONObject.toJSON(WrappedResult.successWrappedResult(tokenVO)));
			} else {
				response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
				response.getWriter().print(JSONObject.toJSON(WrappedResult.failedWrappedResult("登录失败")));
			}
		} catch (Exception e) {
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			response.getWriter().print(JSONObject.toJSON("Token生成失败"));
		}
	}

	/**
	 * 获取用户菜单和权限
	 */
	private Map<String, List<AuthAndMenu>> getAuthAndAuth(SysUser sysUser, List<String> list) {
		Map<String, List<AuthAndMenu>> map = new HashMap<>();
		List<SysAuth> authList = authMapper.getAuthByUser(sysUser.getId());
		if (authList != null && authList.size() > 0) {
			List<AuthAndMenu> authListVO = authList.stream().filter(o -> list.contains(o.getCode())).map(AuthAndMenu::authTOAuth).collect(Collectors.toList());
			map.put("authList", authListVO);
		} else {
			map.put("authList", new ArrayList<>());
		}
		List<SysAuth> menuList = authMapper.getMenuByUser(sysUser.getId());
		if (menuList != null && menuList.size() > 0) {
			List<AuthAndMenu> mList = menuList.stream().map(AuthAndMenu::authTOMenu).collect(Collectors.toList());
			Map<Integer, List<AuthAndMenu>> menuMap = new HashMap<>();
			//进行树形菜单封装
			for (AuthAndMenu menu : mList) {
				int parentId = menu.getParentId() == null ? 0 : menu.getParentId();
				boolean flag = menuMap.containsKey(parentId);
				List<AuthAndMenu> tempList = flag ? menuMap.get(parentId) : new ArrayList<>();
				tempList.add(menu);
				menuMap.put(parentId, tempList);
			}
			List<AuthAndMenu> parents = menuMap.get(0);
			for (AuthAndMenu output : parents) {
				output.setChilds(createMenuTree(menuMap, output.getId()));
			}
			map.put("menuList", parents);
		} else {
			map.put("menuList", new ArrayList<>());
		}
		return map;
	}

	/**
	 * 构造菜单树
	 */
	private List<AuthAndMenu> createMenuTree(Map<Integer, List<AuthAndMenu>> map, Integer parentId) {
		List<AuthAndMenu> outputs = map.get(parentId);
		if (outputs != null && !outputs.isEmpty()) {
			for (AuthAndMenu output : outputs) output.setChilds(createMenuTree(map, output.getId()));
		}
		return outputs;
	}

	/**
	 * 认证失败返回统一格式的JSON
	 */
	@Override
	protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response, AuthenticationException failed) throws IOException {//④
		response.setContentType("application/json");
		response.setStatus(HttpServletResponse.SC_OK);
		response.setCharacterEncoding("UTF-8");
		response.getWriter().print(JSONObject.toJSON(WrappedResult.failedWrappedResult(failed.getMessage())));
	}
}
