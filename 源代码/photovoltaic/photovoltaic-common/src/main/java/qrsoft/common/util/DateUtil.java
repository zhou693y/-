package qrsoft.common.util;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateUtil {

	/**
	 * 年月
	 */
	public static final String YYMM = "yyyy-MM";

	/**
	 * 年月日
	 */
	public static final String YYMMDD = "yyyy-MM-dd";

	/**
	 * 年月日时分秒
	 */
	public static final String YYMMDD_HHMMSS = "yyyy-MM-dd HH:mm:ss";

	/**
	 * 获取今天的日期格式
	 *
	 * @return 今天的日期格式
	 */
	public static Date getToDayDate() {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.MILLISECOND, 0);
		return calendar.getTime();
	}

	/**
	 * 获取本月的日期格式
	 *
	 * @return 本月的日期格式
	 */
	public static Date getToMonthDate() {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		calendar.set(calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), 1, 0, 0, 0);
		calendar.set(Calendar.MILLISECOND, 0);
		return calendar.getTime();
	}

	/**
	 * 获取今年的日期格式
	 *
	 * @return 今年的日期格式
	 */
	public static Date getToYearDate() {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		calendar.set(calendar.get(Calendar.YEAR), Calendar.JANUARY, 1, 0, 0, 0);
		calendar.set(Calendar.MILLISECOND, 0);
		return calendar.getTime();
	}

	/**
	 * 获取date时间后day天的时间
	 *
	 * @param date 时间
	 * @param day  天数
	 * @return day天后的时间
	 */
	public static Date addDay(Date date, Integer day) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.add(Calendar.DAY_OF_YEAR, day);
		return calendar.getTime();
	}

	/**
	 * 获取date时间后month月的时间
	 *
	 * @param date  时间
	 * @param month 月数
	 * @return month月后的时间
	 */
	public static Date addMonth(Date date, Integer month) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.add(Calendar.MONTH, month);
		return calendar.getTime();
	}

	/**
	 * 获取date时间后year年的时间
	 *
	 * @param date 时间
	 * @param year 年数
	 * @return year年后的时间
	 */
	public static Date addYear(Date date, Integer year) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.add(Calendar.YEAR, year);
		return calendar.getTime();
	}

	/**
	 * 获取date时间前day天的时间
	 *
	 * @param date 时间
	 * @param day  天数
	 * @return day天前的时间
	 */
	public static Date beforeDay(Date date, Integer day) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.add(Calendar.DAY_OF_YEAR, 0 - day);
		return calendar.getTime();
	}

	/**
	 * 获取当前时间的字符串形式
	 *
	 * @param type 时间的字符串格式
	 * @return 当前时间的字符串形式
	 */
	public static String currentDateStr(String type) {
		SimpleDateFormat sdf = new SimpleDateFormat(type);
		return sdf.format(new Date());
	}

	/**
	 * 时间的字符串格式转Date格式
	 *
	 * @param time 时间字符串
	 * @param type 时间格式
	 * @return 时间的Date格式
	 * @throws Exception 时间转换的异常
	 */
	public static Date stringToDate(String time, String type) throws Exception {
		SimpleDateFormat sdf = new SimpleDateFormat(type);
		return sdf.parse(time);
	}

	public static String dateToString(Date date,String type){
		SimpleDateFormat sdf = new SimpleDateFormat(type);
		return sdf.format(date);
	}

	/**
	 * @Description : 获取当年第一天日期
	 * @Author : Young
	 * @Date : 2021/4/26 9:59
	 * @param : [year, type]
	 * @return :
	 **/
	public static String yearFirstDateStr(int year, String type) {
		Calendar calendar = Calendar.getInstance();
		calendar.clear();
		calendar.set(Calendar.YEAR, year);
		Date currYearFirst = calendar.getTime();

		SimpleDateFormat sdf = new SimpleDateFormat(type);
		return sdf.format(currYearFirst);
	}
}
