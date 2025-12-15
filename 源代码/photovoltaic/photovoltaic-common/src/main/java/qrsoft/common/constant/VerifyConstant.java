package qrsoft.common.constant;

public class VerifyConstant {

	/**
	 * 大陆地区手机号
	 */
	public static final String MOBILE = "^(13[0-9]|14[5|7]|1[5|7][0-9]|18[0-3|5-9])\\d{8}$";

	/**
	 * 弱密码（不包含特殊字符）
	 * 必须包含字母和数字的组合，不能使用特殊字符，长度在 6-16 之间
	 */
	public static final String PASSWORD = "^(?=.*\\d)(?=.*[a-zA-Z])[a-zA-Z0-9]{6,16}$";

	/**
	 * 邮箱格式
	 */
	public static final String EMAIL = "^\\w+([-+.]\\w+)*@\\w+([-.]\\w+)*\\.\\w+([-.]\\w+)*$";
}
