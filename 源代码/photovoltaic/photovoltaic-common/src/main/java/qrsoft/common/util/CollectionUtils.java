package qrsoft.common.util;

import java.util.Collection;

public class CollectionUtils {

	/**
	 * 判断集合是否为空
	 *
	 * @param coll 集合
	 * @return 集合是否为空
	 */
	public static boolean isEmpty(Collection<?> coll) {
		return (coll == null || coll.isEmpty());
	}

	/**
	 * 判断集合是否不为空
	 *
	 * @param coll 集合
	 * @return 集合是否不为空
	 */
	public static boolean isNotEmpty(Collection<?> coll) {
		return !isEmpty(coll);
	}
}
