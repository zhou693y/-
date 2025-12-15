package qrsoft.common.util;

import java.util.regex.Matcher;

/**
 * SQl模糊查询处理类
 */
public class SQLUtil {
	public static String filter(String str) {
		str = str.trim();
		str = str.replaceAll("\\\\", Matcher.quoteReplacement("\\\\\\"));
		str = str.replaceAll("_", "\\\\_");
		str = str.replaceAll("%", "\\\\%");
		str = str.replaceAll("'", "\\\\'");
		return str;
	}
}
