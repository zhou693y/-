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
import qrsoft.common.entity.DataInverter;
import qrsoft.common.entity.Fault;
import qrsoft.common.entity.KWhInverter;
import qrsoft.common.util.DateUtil;
import qrsoft.spark.mapper.FaultMapper;
import qrsoft.spark.mapper.KWhInverterMapper;
import qrsoft.spark.util.HBaseUtil;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * 逆变器数据操作
 */
@Component
public class InverterService {

	@Autowired
	private FaultMapper faultMapper;

	@Autowired
	private StringRedisTemplate redisTemplate;

	@Autowired
	private RestHighLevelClient restHighLevelClient;

	@Autowired
	private KWhInverterMapper inverterMapper;

	//HBase表名
	private static final String HBASE_TABLE = "InverterInfo";

	//HBase列簇
	private static final String FAMILY = "f";

	/**
	 * 上传的逆变器数据存储到Redis，异常数据存储到数据库
	 *
	 * @param inverter 上传的逆变器数据
	 */
	public void save(DataInverter inverter) {
		Date date;
		//数据清洗检查
		try {
			Fault fault = new Fault();
			fault.setStation(inverter.getStation());
			fault.setDeviceName(inverter.getName());
			fault.setDeviceType(SparkConstant.INVERTER);
			Random random = new Random();
			fault.setFaultLevel(random.nextInt(3));
			fault.setFaultTime(DateUtil.stringToDate(inverter.getCreateTime(), DateUtil.YYMMDD_HHMMSS));
			date = fault.getFaultTime();
			fault.setFaultDesc("逆变器数据异常：" + inverter);
			double percentage = (Double.parseDouble(inverter.getInverter()) * (Double.parseDouble(inverter.getDcCabinet()) * 15)) / 1000;
			if (percentage > 1.00) {
				faultMapper.insert(fault);
				return;
			}
		} catch (Exception e) {
			System.err.println("逆变器数据清洗失败：" + e.getMessage());
			System.err.println(inverter);
			return;
		}
		//生成HBase的rowKey
		String rowKey = String.valueOf(date.getTime()) + inverter.getName().hashCode();
		//生成HBase存储参数
		Map<String, String> map = new HashMap<>();
		map.put("station", inverter.getStation().toString());
		map.put("ammeterName", inverter.getAmmeterName());
		map.put("name", inverter.getName());
		map.put("createTime", String.valueOf(date.getTime()));
		map.put("dcCabinet", inverter.getDcCabinet());
		map.put("inverter", inverter.getInverter());
		//生成ES存储参数
		Map<String, Object> mapES = new HashMap<>();
		mapES.put("station", inverter.getStation());
		mapES.put("ammeterName", inverter.getAmmeterName());
		mapES.put("name", inverter.getName());
		mapES.put("createTime", date.getTime());
		mapES.put("dcCabinet", Double.valueOf(inverter.getDcCabinet()));
		mapES.put("inverter", Double.valueOf(inverter.getInverter()));
		mapES.put("rowKey", rowKey);
		//数据保存到HBase
		try {
			HBaseUtil.insertRowData(HBASE_TABLE, rowKey, FAMILY, map);
		} catch (Exception e) {
			System.err.println("逆变器数据保存HBase失败：" + e.getMessage());
			return;
		}
		//数据保存到ES
		try {
			//创建请求,并指定规则
			IndexRequest request = new IndexRequest("inverter");
			//将对象放入请求
			request.source(JSONObject.toJSONString(mapES), XContentType.JSON);
			//客户端发送请求,获取响应的结果
			restHighLevelClient.index(request, RequestOptions.DEFAULT);
		} catch (Exception e) {
			System.err.println("逆变器数据保存ES失败：" + e.getMessage());
		}
		//数据保存到Redis
		try {
			String key = inverter.getStation() + "," + inverter.getAmmeterName() + "," + inverter.getName();
			Boolean hasKey = redisTemplate.hasKey(key);
			if (hasKey != null && hasKey) redisTemplate.delete(key);
			redisTemplate.boundValueOps(key).set(JSONObject.toJSONString(inverter));
		} catch (Exception e) {
			System.err.println("逆变器数据保存Redis失败：" + e.getMessage());
		}
		//数据统计进入MySQL的天发电量表
		try {
			Date today = DateUtil.getToDayDate();
			QueryWrapper<KWhInverter> query = new QueryWrapper<>();
			query.eq("power_date", today).eq("inverter", inverter.getName());
			KWhInverter kWhInverter = inverterMapper.selectOne(query);
			if (kWhInverter == null) {
				kWhInverter = new KWhInverter();
				kWhInverter.setPowerDate(today);
				kWhInverter.setInverter(inverter.getName());
				kWhInverter.setAmmeter(inverter.getAmmeterName());
				inverterMapper.insert(kWhInverter);
			}
			kWhInverter.setKwh(kWhInverter.getKwh() == null ? Double.parseDouble(inverter.getInverter()) : BigDecimal.valueOf(kWhInverter.getKwh()).add(BigDecimal.valueOf(Double.parseDouble(inverter.getInverter()))).doubleValue());
			inverterMapper.updateById(kWhInverter);
		} catch (Exception e) {
			System.err.println("统计inverter天发电量出错");
		}
	}
}
