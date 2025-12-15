package qrsoft.information.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * @author Created by Young on 2021/4/25
 */
public class DateUtils {
    /**
     * @Description: 获取 除今天的最近三十天 的开始天和结束天，格式为yyyy-MM-dd
     * @Author: Young
     * @Date: 2021/4/25 14:06
     * @param: []
     * @return:
     **/
    public static String[] lastThityDayBetween() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar cal=Calendar.getInstance();
        cal.add(Calendar.DATE,-1);
        // 昨天
        String end = sdf.format(cal.getTime());
        // 由于前面减了1天了，所以这里再减29，就整好30天
        cal.add(Calendar.DATE,-29);
        // 排除今天的最近三十天的截止天
        String start = sdf.format(cal.getTime());

        // 输出数组
        String[] res = {start,end};
        return res;
    }

    /**
     * 获取 除今天的未来三十天 的开始天和结束天，格式为yyyy-MM-dd
     * @return
     */
    public static String[] nextThityDayBetween() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar cal=Calendar.getInstance();
        cal.add(Calendar.DATE,+1);
        // 昨天
        String start = sdf.format(cal.getTime());
        // 由于前面加了1天了，所以这里再加29，就整好30天
        cal.add(Calendar.DATE,+29);
        // 排除今天的最近三十天的截止天
        String end = sdf.format(cal.getTime());

        // 输出数组
        String[] res = {start,end};
        return res;
    }
}
