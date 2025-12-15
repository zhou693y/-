package qrsoft.information.utils;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import qrsoft.common.util.MapUtils;
import qrsoft.information.dto.vo.R;

import javax.servlet.http.HttpServletRequest;

@Component
public class LoginUtil {

	@Autowired
	private StringRedisTemplate redisTemplate;

	/**
	 * 根据请求的token获取用户id
	 *
	 * @param request 请求信息
	 * @return 用户id
	 */
	public String getLoginUserId(HttpServletRequest request) {
		String token = request.getHeader("Authorization");
		R r = TokenUtil.valid(token);
		return MapUtils.getString(r.getPayloadMap(), "id");
	}

	/**
	 * 清楚token
	 *
	 * @param id 用户id（Integer）
	 */
	public void delToken(Integer id) {
		if (id == null) return;
		delToken(id.toString());
	}

	/**
	 * 清楚token
	 *
	 * @param id 用户id（String）
	 */
	public void delToken(String id) {
		if (StringUtils.isBlank(id)) return;
		Boolean hasUser = redisTemplate.hasKey(id);
		if (hasUser != null && hasUser) {
			String token = redisTemplate.boundValueOps(id).get();
			if (token != null) {
				Boolean hasToken = redisTemplate.hasKey(token);
				if (hasToken != null && hasToken) redisTemplate.delete(token);
			}
			redisTemplate.delete(id);
		}
	}
}
