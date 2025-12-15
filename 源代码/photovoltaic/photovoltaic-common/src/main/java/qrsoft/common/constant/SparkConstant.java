package qrsoft.common.constant;

/**
 * Spark相关常量类
 */
public class SparkConstant {

	/**
	 * 汇流箱名称
	 */
	public static final String COMBINER_BOX = "combinerBox";

	/**
	 * 直流柜名称
	 */
	public static final String DC_CABINET = "dcCabinet";

	/**
	 * 逆变器名称
	 */
	public static final String INVERTER = "inverter";

	/**
	 * 电表名称
	 */
	public static final String AMMETER = "ammeter";

	/**
	 * 气象名称
	 */
	public static final String WEATHER = "weather";

	/**
	 * zookeeper中存储kafka的topic的路径
	 * 连接zookeeper客户端 可查看目录；
	 * ./zkCli.sh -server 127.0.0.1:2181
	 * ls /brokers/topics/
	 */
	public static final String ZK_KAFKA_TOPICS_DIR = "/brokers/topics/";
}
