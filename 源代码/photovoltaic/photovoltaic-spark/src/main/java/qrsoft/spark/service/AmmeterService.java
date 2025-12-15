package qrsoft.spark.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.xcontent.XContentType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import qrsoft.common.constant.SparkConstant;
import qrsoft.common.entity.DataAmmeter;
import qrsoft.common.entity.Fault;
import qrsoft.common.entity.KWhAmmeter;
import qrsoft.common.util.DateUtil;
import qrsoft.spark.mapper.FaultMapper;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import qrsoft.spark.mapper.KWhAmmeterMapper;
import qrsoft.spark.util.HBaseUtil;

/**
 * 电表数据操作
 */
@Component
public class AmmeterService {

	@Autowired
	private FaultMapper faultMapper;

	@Autowired
	private StringRedisTemplate redisTemplate;

	@Autowired
	private RestHighLevelClient restHighLevelClient;

	@Autowired
	private KWhAmmeterMapper ammeterMapper;

	//HBase表名
	private static final String HBASE_TABLE = "AmmeterInfo";

	//HBase列簇
	private static final String FAMILY = "f";

	private static Map<String, KWhAmmeter> yAndTMap = new HashMap<>();

	private final Map<String, Double> ammeterMap = new HashMap<>();

	private Date todayDatePublic = null;

	/**
	 * 上传的电表数据存储到HBase、ES、Redis，异常数据存储到数据库
	 *
	 * @param ammeter 上传的电表数据
	 */
	public void save(DataAmmeter ammeter) {
		Date date;
		//数据清洗检查
		try {
			Fault fault = new Fault();
			fault.setStation(ammeter.getStation());
			fault.setDeviceName(ammeter.getName());
			fault.setDeviceType(SparkConstant.AMMETER);
			Random random = new Random();
			fault.setFaultLevel(random.nextInt(3));
			fault.setFaultTime(DateUtil.stringToDate(ammeter.getCreateTime(), DateUtil.YYMMDD_HHMMSS));
			date = fault.getFaultTime();
			fault.setFaultDesc("电表数据异常：" + ammeter);
			int i = 0;
			if (ammeterMap.containsKey(ammeter.getName())) {
				double percentage = (Double.parseDouble(ammeter.getAmmeter()) - ammeterMap.get(ammeter.getName())) / Double.parseDouble(ammeter.getInverter());
				if (percentage > 1.00) i = faultMapper.insert(fault);
			}
			ammeterMap.put(ammeter.getName(), Double.parseDouble(ammeter.getAmmeter()));
			if (i != 0) return;
		} catch (Exception e) {
			System.err.println("电表数据清洗失败：" + e.getMessage());
			System.err.println(ammeter);
			return;
		}
		//生成HBase的rowKey
		String rowKey = String.valueOf(date.getTime()) + ammeter.getName().hashCode();
		//生成HBase存储参数
		Map<String, String> map = new HashMap<>();
		map.put("station", ammeter.getStation().toString());
		map.put("name", ammeter.getName());
		map.put("createTime", String.valueOf(date.getTime()));
		map.put("inverter", ammeter.getInverter());
		map.put("ammeter", ammeter.getAmmeter());
		//生成ES存储参数
		Map<String, Object> mapES = new HashMap<>();
		mapES.put("station", ammeter.getStation());
		mapES.put("name", ammeter.getName());
		mapES.put("createTime", date.getTime());
		mapES.put("inverter", Double.valueOf(ammeter.getInverter()));
		mapES.put("ammeter", Double.valueOf(ammeter.getAmmeter()));
		mapES.put("rowKey", rowKey);
		//数据保存到HBase
		try {
			HBaseUtil.insertRowData(HBASE_TABLE, rowKey, FAMILY, map);
		} catch (Exception e) {
			System.err.println("电表数据保存HBase失败：" + e.getMessage());
			return;
		}
		//数据保存到ES
		try {
			//创建请求,并指定规则
			IndexRequest request = new IndexRequest("ammeter");
			//将对象放入请求
			request.source(JSONObject.toJSONString(mapES), XContentType.JSON);
			//客户端发送请求,获取响应的结果
			restHighLevelClient.index(request, RequestOptions.DEFAULT);
		} catch (Exception e) {
			System.err.println("电表数据保存ES失败：" + e.getMessage());
		}
		//数据保存到Redis
		try {
			String key = ammeter.getStation() + "," + ammeter.getName();
			Boolean hasKey = redisTemplate.hasKey(key);
			if (hasKey != null && hasKey) redisTemplate.delete(key);
			redisTemplate.boundValueOps(key).set(JSONObject.toJSONString(ammeter));
		} catch (Exception e) {
			System.err.println("电表数据保存Redis失败：" + e.getMessage());
		}
		//数据统计进入MySQL的天发电量表
		try {
			Date todayDate = DateUtil.getToDayDate();
			if (todayDatePublic == null) todayDatePublic = todayDate;
			String yesterdayKey = ammeter.getName() + "yesterday";
			String todayKey = ammeter.getName() + "today";
			KWhAmmeter yesterday = yAndTMap.get(yesterdayKey);
			if (yesterday == null || todayDatePublic != todayDate) {
				//获取昨天的发电量统计数据
				yesterday = ammeterMapper.selectOne(new QueryWrapper<KWhAmmeter>().eq("power_date", DateUtil.addDay(todayDate, -1)).eq("ammeter", ammeter.getName()));
				//昨天该电表的数据存入yAndTMap
				yAndTMap.put(yesterdayKey, yesterday);
			}
			KWhAmmeter today = yAndTMap.get(todayKey);
			if (today == null || todayDatePublic != todayDate) {
				//获取今天的发电量统计数据
				today = ammeterMapper.selectOne(new QueryWrapper<KWhAmmeter>().eq("power_date", todayDate).eq("ammeter", ammeter.getName()));
				if (today == null) {
					today = new KWhAmmeter();
					today.setPowerDate(todayDate);
					today.setAmmeter(ammeter.getName());
					ammeterMapper.insert(today);
				}
				//今天该电表的数据存入yAndTMap
				yAndTMap.put(todayKey, today);
				todayDatePublic = todayDate;
			}
			today.setKwh(BigDecimal.valueOf(Double.parseDouble(ammeter.getAmmeter())).subtract(BigDecimal.valueOf((yesterday == null || yesterday.getEndKwh() > Double.parseDouble(ammeter.getAmmeter()) ? 0 : yesterday.getEndKwh()))).doubleValue());
			today.setEndKwh(Double.parseDouble(ammeter.getAmmeter()));
			ammeterMapper.updateById(today);
		} catch (Exception e) {
			System.err.println("统计ammeter天发电量出错");
		}
	}
}
