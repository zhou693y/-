package qrsoft.information.dto.vo;

import lombok.Getter;
import org.springframework.security.access.AccessDeniedException;

import java.io.Serializable;

public class WrappedResult<T> implements Serializable {

	private static final long serialVersionUID = 1L;

	private static final String ERROR = "error";

	private static final String SUCCESS = "success";

	/**
	 * 接口状态
	 */
	@Getter
	private final boolean successful;

	/**
	 * 接口返回数据
	 */
	@Getter
	private final T resultValue;

	/**
	 * 接口错误信息
	 */
	@Getter
	private final String resultHint;

	/**
	 * 接口返回状态
	 * 失败：401，403，error
	 * 成功：success
	 */
	@Getter
	private final String type;

	/**
	 * 返回成功数据
	 *
	 * @param data 返回数据主题
	 * @param <T>  成功返回数据类型
	 * @return 封装数据
	 */
	public static <T> WrappedResult<T> successWrappedResult(T data) {
		return new WrappedResult<>(true, data, "", SUCCESS);
	}

	/**
	 * 返回失败数据
	 *
	 * @param exMessage 失败原因
	 * @param <T>       成功返回数据类型
	 * @return 封装数据
	 */
	public static <T> WrappedResult<T> failedWrappedResult(String exMessage) {
		return new WrappedResult<>(false, null, exMessage, ERROR);
	}

	/**
	 * 返回失败数据
	 *
	 * @param e    失败异常
	 * @param data 结果
	 * @return 封装数据
	 */
	public static WrappedResult<Boolean> failedWrappedResult(Exception e, Boolean data) {
		if ("java.lang.RuntimeException".equals(e.getClass().getName())) {
			return new WrappedResult<>(false, data, e.getMessage(), ERROR);
		} else if ("org.springframework.security.access.AccessDeniedException".equals(e.getClass().getName())) {
			throw new AccessDeniedException(e.getMessage());
		} else {
			return new WrappedResult<>(false, data, "操作失败", ERROR);
		}
	}

	/**
	 * 返回失败数据
	 *
	 * @param e   失败异常
	 * @param <T> 成功返回数据类型
	 * @return 封装数据
	 */
	public static <T> WrappedResult<T> failedWrappedResult(Exception e) {
		if ("java.lang.RuntimeException".equals(e.getClass().getName())) {
			return new WrappedResult<>(false, null, e.getMessage(), ERROR);
		} else if ("org.springframework.security.access.AccessDeniedException".equals(e.getClass().getName())) {
			throw new AccessDeniedException(e.getMessage());
		} else {
			return new WrappedResult<>(false, null, "操作失败", ERROR);
		}
	}

	/**
	 * 返回失败数据
	 *
	 * @param e         失败异常
	 * @param exMessage 失败信息
	 * @param <T>       成功返回数据类型
	 * @return 封装数据
	 */
	public static <T> WrappedResult<T> failedWrappedResult(Exception e, String exMessage) {
		if ("java.lang.RuntimeException".equals(e.getClass().getName())) {
			return new WrappedResult<>(false, null, e.getMessage(), ERROR);
		} else if ("org.springframework.security.access.AccessDeniedException".equals(e.getClass().getName())) {
			throw new AccessDeniedException(e.getMessage());
		} else {
			return new WrappedResult<>(false, null, exMessage, ERROR);
		}
	}

	/**
	 * 返回失败数据
	 *
	 * @param exMessage 失败信息
	 * @param type      失败网络状态码
	 * @param <T>       成功返回数据类型
	 * @return 封装数据
	 */
	public static <T> WrappedResult<T> failedWrappedResult(String exMessage, String type) {
		return new WrappedResult<>(false, null, exMessage, type);
	}

	private WrappedResult(boolean isSuccess, T data, String resultHint, String type) {
		this.successful = isSuccess;
		this.resultValue = data;
		this.resultHint = resultHint;
		this.type = type;
	}
}
