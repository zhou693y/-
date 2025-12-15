package qrsoft.common.constant;

/**
 * 日志路径信息
 */
public class PathConstant {

	/**
	 * 目录，必须事先创建
	 */
	private static final String ROOT_DIR = "/opt/module/photovoltaic/logs";

	/**
	 * 电表日志路径
	 */
	public static final String AMMETER = ROOT_DIR + "/ammeter.log";

	/**
	 * 逆变器日志路径
	 */
	public static final String INVERTER = ROOT_DIR + "/inverter.log";

	/**
	 * 直流柜日志路径
	 */
	public static final String DC_CABINET = ROOT_DIR + "/dcCabinet.log";

	/**
	 * 汇流箱日志路径
	 */
	public static final String COMBINER_BOX = ROOT_DIR + "/combinerBox.log";

	/**
	 * 气象日志路径
	 */
	public static final String WEATHER = ROOT_DIR + "/weather.log";
}
