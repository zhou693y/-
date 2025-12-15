package qrsoft.spark.service;

import com.alibaba.fastjson.JSONObject;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.xcontent.XContentType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import qrsoft.common.constant.SparkConstant;
import qrsoft.common.entity.DataCombinerBox;
import qrsoft.common.entity.Fault;
import qrsoft.common.util.DateUtil;
import qrsoft.spark.mapper.FaultMapper;
import qrsoft.spark.util.HBaseUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * 汇流柜数据操作
 */
@Component
public class CombinerBoxService {

	@Autowired
	private FaultMapper faultMapper;

	@Autowired
	private StringRedisTemplate redisTemplate;

	@Autowired
	private RestHighLevelClient restHighLevelClient;

	//HBase表名
	private static final String HBASE_TABLE = "CombinerBoxInfo";

	//HBase列簇
	private static final String FAMILY = "f";

	/**
	 * 上传的汇流柜数据存储到Redis，异常数据存储到数据库
	 *
	 * @param combinerBox 上传的汇流柜数据
	 */
	public void save(DataCombinerBox combinerBox) {
		Date date;
		//数据清洗检查
		try {
			Fault fault = new Fault();
			fault.setStation(combinerBox.getStation());
			fault.setDeviceName(combinerBox.getName());
			fault.setDeviceType(SparkConstant.COMBINER_BOX);
			Random random = new Random();
			fault.setFaultLevel(random.nextInt(3));
			fault.setFaultTime(DateUtil.stringToDate(combinerBox.getCreateTime(), DateUtil.YYMMDD_HHMMSS));
			date = fault.getFaultTime();
			fault.setFaultDesc("汇流箱数据异常：" + combinerBox);
			double percentage = Double.parseDouble(combinerBox.getCombinerBox()) / combinerBox.getCombinerBoxIns().stream().mapToDouble(Double::parseDouble).sum();
			if (percentage > 1.00) {
				faultMapper.insert(fault);
				return;
			}
		} catch (Exception e) {
			System.err.println("电表数据清洗失败：" + e.getMessage());
			System.err.println(combinerBox);
			return;
		}
		//生成HBase的rowKey
		String rowKey = String.valueOf(date.getTime()) + combinerBox.getName().hashCode();
		//生成HBase存储参数
		Map<String, String> map = new HashMap<>();
		map.put("station", combinerBox.getStation().toString());
		map.put("ammeterName", combinerBox.getAmmeterName());
		map.put("inverterName", combinerBox.getInverterName());
		map.put("dcCabinetName", combinerBox.getDcCabinetName());
		map.put("name", combinerBox.getName());
		map.put("createTime", String.valueOf(date.getTime()));
		map.put("combinerBoxIns", JSONObject.toJSONString(combinerBox.getCombinerBoxIns()));
		map.put("combinerBox", combinerBox.getCombinerBox());
		//生成ES存储参数
		Map<String, Object> mapES = new HashMap<>();
		mapES.put("station", combinerBox.getStation());
		mapES.put("ammeterName", combinerBox.getAmmeterName());
		mapES.put("inverterName", combinerBox.getInverterName());
		mapES.put("dcCabinetName", combinerBox.getDcCabinetName());
		mapES.put("name", combinerBox.getName());
		mapES.put("createTime", date.getTime());
		mapES.put("combinerBoxIns", combinerBox.getCombinerBoxIns());
		mapES.put("combinerBox", Double.valueOf(combinerBox.getCombinerBox()));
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
			IndexRequest request = new IndexRequest("combiner_box");
			//将对象放入请求
			request.source(JSONObject.toJSONString(mapES), XContentType.JSON);
			//客户端发送请求,获取响应的结果
			restHighLevelClient.index(request, RequestOptions.DEFAULT);
		} catch (Exception e) {
			System.err.println("电表数据保存ES失败：" + e.getMessage());
		}
		//数据保存到Redis
		try {
			String key = combinerBox.getStation() + "," + combinerBox.getAmmeterName() + "," +
					combinerBox.getInverterName() + "," + combinerBox.getDcCabinetName() + "," + combinerBox.getName();
			Boolean hasKey = redisTemplate.hasKey(key);
			if (hasKey != null && hasKey) redisTemplate.delete(key);
			redisTemplate.boundValueOps(key).set(JSONObject.toJSONString(combinerBox));
		} catch (Exception e) {
			System.err.println("电表数据保存Redis失败：" + e.getMessage());
		}
	}
}
