package qrsoft.common.util;

import java.util.Map;

public class MapUtils {

	/**
	 * 从Map<Object, Object>中根据key获取对应的value，并将value以String格式返回，无值返回null
	 *
	 * @param map 数据Map
	 * @param key 数据key
	 * @return value的String格式
	 */
	public static String getString(final Map<?, Object> map, final Object key) {
		if (map == null) return null;
		Object answer = map.get(key);
		if (answer == null) return null;
		else return answer.toString();
	}

	/**
	 * 从Map<Object, Object>中根据key获取对应的value，并将value以String格式返回，无值返回默认值
	 *
	 * @param map          数据Map
	 * @param key          数据key
	 * @param defaultValue 默认value值
	 * @return value的String格式
	 */
	public static String getString(Map<?, Object> map, Object key, String defaultValue) {
		String answer = getString(map, key);
		if (answer == null) answer = defaultValue;
		return answer;
	}
}
