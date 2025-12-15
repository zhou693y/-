package qrsoft.information.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import qrsoft.common.entity.Log;
import qrsoft.information.mapper.LogMapper;
import qrsoft.information.utils.LoginUtil;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.Objects;

/**
 * 系统日志，切面处理类
 * 本地数据库，比不加切面多10ms
 */
@Aspect
@Component
public class SysLogAspect {

	@Autowired
	private LogMapper mapper;

	@Autowired
	private LoginUtil loginUtil;

	@Pointcut("@annotation(qrsoft.information.aspect.SysLog)")
	public void logPointCut() {         //***A***

	}

	@After("logPointCut()")         //***A***
	public void after(JoinPoint point) {
		//保存日志
		saveSysLog(point);
	}

	private void saveSysLog(JoinPoint point) {
		HttpServletRequest request = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes())).getRequest();
		Log log = new Log();
		// 获取请求参数
		Object[] args = point.getArgs();
		StringBuilder builder = new StringBuilder();
		for (Object obj : args) builder.append(obj).append(";");
		log.setContent(builder.toString());
		log.setSubmitTime(new Date());
		//登录模块完成后获取操作人的id
		log.setUserId(loginUtil.getLoginUserId(request));
		Signature signature = point.getSignature();
		SysLog lg = ((MethodSignature) signature).getMethod().getAnnotation(SysLog.class);
		log.setAction(lg.action());
		mapper.insert(log);
	}

}
