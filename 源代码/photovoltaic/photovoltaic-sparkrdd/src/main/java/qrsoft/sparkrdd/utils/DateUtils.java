package qrsoft.sparkrdd.utils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * @ClassName DateUtil
 * @Description
 * @Author zh
 * @Date 2021/4/20 15:28
 */

public class DateUtils {

	/**
	 * 获取 除今天的未来三十天 ，格式为yyyy-MM-dd
	 *
	 * @return
	 */
	public static List<String> nextThityDay() {

		List<String> res = new ArrayList<String>();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Calendar cal = Calendar.getInstance();
		for (int i = 0; i < 30; i++) {
			// 向未来推一天
			cal.add(Calendar.DATE, +1);
			String nextDay = sdf.format(cal.getTime());
			res.add(nextDay);
		}

		return res;
	}
}
