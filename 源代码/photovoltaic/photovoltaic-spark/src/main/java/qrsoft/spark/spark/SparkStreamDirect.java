package qrsoft.spark.spark;

import com.alibaba.fastjson.JSONObject;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.spark.SparkConf;
import org.apache.spark.streaming.Durations;
import org.apache.spark.streaming.api.java.JavaInputDStream;
import org.apache.spark.streaming.api.java.JavaStreamingContext;
import org.apache.spark.streaming.kafka010.ConsumerStrategies;
import org.apache.spark.streaming.kafka010.KafkaUtils;
import org.apache.spark.streaming.kafka010.LocationStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import qrsoft.common.constant.SparkConstant;
import qrsoft.common.entity.*;
import qrsoft.spark.service.*;

import java.util.*;

/**
 * SparkStreaming读取Kafka数据源有两种模式:Receiver的方式&Direct方式
 * <p>
 * 基于基于Direct方式
 */
@Component
public class SparkStreamDirect implements ApplicationRunner {

	@Value("${spring.kafka.bootstrap-servers}")
	private String kafkaBootstrapServers;

	@Value("${spring.kafka.consumer.group-id}")
	private String kafkaGroupId;

	@Value("${spring.kafka.consumer.enable-auto-commit}")
	private Boolean kafkaEnableAutoCommit;

	@Value("${spring.kafka.consumer.key-deserializer}")
	private String kafkaKeyDeserializer;

	@Value("${spring.kafka.consumer.value-deserializer}")
	private String kafkaValueDeserializer;

	@Autowired
	private WeatherService weatherService;

	@Autowired
	private CombinerBoxService combinerBoxService;

	@Autowired
	private InverterService inverterService;

	@Autowired
	private DcCabinetService dcCabinetService;

	@Autowired
	private AmmeterService ammeterService;

	private final String[] topicArr = {SparkConstant.AMMETER, SparkConstant.COMBINER_BOX,
			SparkConstant.DC_CABINET, SparkConstant.INVERTER, SparkConstant.WEATHER};

	/**
	 * The first thing a spark program must do is to create a SparkContext object,which tells spark how to access a cluster.
	 * Spark程序必须做的第一件事是创建一个SparkContext对象，该对象告诉spark如何访问集群。
	 * To create a SparkContext you first need to build a SparkConf object that contains information about your application.
	 * 要创建SparkContext，您首先需要构建一个SparkConf对象(包含一些应用程序信息：application name、core、memory)。
	 */
	@Override
	public void run(ApplicationArguments args) {
		// 创建SparkConf对象,包含spark应用的设置信息（setMaster参数：local、standalone、yarn、mesos）
		SparkConf conf = new SparkConf().setAppName("qst-etl").setMaster("local[*]");
		// spark streaming设置序列化
		conf.set("spark.serializer", "org.apache.spark.serializer.KryoSerializer");
		// 创建JavaStreamingContext对象(Durations.seconds(5)设置多长时间读取kafka)
		JavaStreamingContext streamingContext = new JavaStreamingContext(conf, Durations.seconds(5));
		// 创建Kafka参数Map
		Map<String, Object> kafkaParam = new HashMap<>();
		// 设置kafka服务地址
		kafkaParam.put("bootstrap.servers", kafkaBootstrapServers);
		// 指定KafkaConsumer属于哪个消费者组
		kafkaParam.put(ConsumerConfig.GROUP_ID_CONFIG, kafkaGroupId);
		// 设置消费者的偏移量是否向后台定期提交
		kafkaParam.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, kafkaEnableAutoCommit);
		// 设置密钥的反序列化器类
		kafkaParam.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, kafkaKeyDeserializer);
		// 设置值的反序列化器类
		kafkaParam.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, kafkaValueDeserializer);
		// 设置Kafka中没有初始偏移量或者服务器上不再存在当前偏移量时的操作
		kafkaParam.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "latest");
		// 获取topic集合
		Collection<String> topics = Arrays.asList(topicArr);
		// 获取流
		JavaInputDStream<ConsumerRecord<String, String>> stream = KafkaUtils.createDirectStream(streamingContext,
				LocationStrategies.PreferConsistent(), ConsumerStrategies.Subscribe(topics, kafkaParam));
		// spark stream操作
		stream.foreachRDD(rdd -> {
			// Spark内有collect方法，是Action操作里边的一个算子，可以将RDD类型的数据转化为数组，同时从远程集群是拉取数据到driver端。
			// 弊端：后续所执行的运算和操作就会脱离这个分布式环境而相当于单机环境下运行;数据量过大时，会有内存溢出的风险
			// 优点：调用成员变量不需要序列化，操作sql、redis、hbase、es方便
			List<ConsumerRecord<String, String>> collect = rdd.collect();
			for (ConsumerRecord<String, String> o : collect) {
				String topic = o.topic();
				switch (topic) {
					case SparkConstant.AMMETER:
						DataAmmeter ammeter = JSONObject.parseObject(o.value(), DataAmmeter.class);
						ammeterService.save(ammeter);
						break;
					case SparkConstant.WEATHER:
						DataWeather weather = JSONObject.parseObject(o.value(), DataWeather.class);
						weatherService.save(weather);
						break;
					case SparkConstant.DC_CABINET:
						DataDCCabinet dcCabinet = JSONObject.parseObject(o.value(), DataDCCabinet.class);
						dcCabinetService.save(dcCabinet);
						break;
					case SparkConstant.INVERTER:
						DataInverter inverter = JSONObject.parseObject(o.value(), DataInverter.class);
						inverterService.save(inverter);
						break;
					case SparkConstant.COMBINER_BOX:
						DataCombinerBox combinerBox = JSONObject.parseObject(o.value(), DataCombinerBox.class);
						combinerBoxService.save(combinerBox);
						break;
				}
			}
		});
		streamingContext.start();
		try {
			streamingContext.awaitTermination();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
