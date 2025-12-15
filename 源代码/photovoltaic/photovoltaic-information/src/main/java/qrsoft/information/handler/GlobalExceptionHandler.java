package qrsoft.information.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import qrsoft.information.dto.vo.WrappedResult;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

	//其他异常
	@ExceptionHandler(Exception.class)
	public WrappedResult<?> handleException(Exception e) {
		log.error(e.getMessage(), e);
		return WrappedResult.failedWrappedResult(e);
	}

	//参数校验判断异常
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public WrappedResult<?> methodArgumentValidExceptionHandler(MethodArgumentNotValidException e) {
		log.error(e.getMessage(), e);
		List<ObjectError> list = e.getBindingResult().getAllErrors();
		List<String> str = list.stream().map(ObjectError::getDefaultMessage).distinct().collect(Collectors.toList());
		return WrappedResult.failedWrappedResult(str.toString());
	}
}
