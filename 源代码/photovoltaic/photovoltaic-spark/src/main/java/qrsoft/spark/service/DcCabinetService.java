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
import qrsoft.common.entity.DataDCCabinet;
import qrsoft.common.entity.Fault;
import qrsoft.common.util.DateUtil;
import qrsoft.spark.mapper.FaultMapper;
import qrsoft.spark.util.HBaseUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * 直流箱数据操作
 */
@Component
public class DcCabinetService {

	@Autowired
	private FaultMapper faultMapper;

	@Autowired
	private StringRedisTemplate redisTemplate;

	@Autowired
	private RestHighLevelClient restHighLevelClient;

	//HBase表名
	private static final String HBASE_TABLE = "DcCabinetInfo";

	//HBase列簇
	private static final String FAMILY = "f";

	/**
	 * 上传的直流柜数据存储到Redis，异常数据存储到数据库
	 *
	 * @param dcCabinet 上传的直流柜数据
	 */
	public void save(DataDCCabinet dcCabinet) {
		Date date;
		//数据清洗检查
		try {
			Fault fault = new Fault();
			fault.setStation(dcCabinet.getStation());
			fault.setDeviceName(dcCabinet.getName());
			fault.setDeviceType(SparkConstant.DC_CABINET);
			Random random = new Random();
			fault.setFaultLevel(random.nextInt(3));
			fault.setFaultTime(DateUtil.stringToDate(dcCabinet.getCreateTime(), DateUtil.YYMMDD_HHMMSS));
			date = fault.getFaultTime();
			fault.setFaultDesc("直流柜数据异常：" + dcCabinet);
			double percentage = Double.parseDouble(dcCabinet.getDcCabinet()) / dcCabinet.getDcCabinetIns().stream().mapToDouble(Double::parseDouble).sum();
			if (percentage > 1.00) {
				faultMapper.insert(fault);
				return;
			}
		} catch (Exception e) {
			System.err.println("直流柜数据清洗失败：" + e.getMessage());
			System.err.println(dcCabinet);
			return;
		}
		//生成HBase的rowKey
		String rowKey = String.valueOf(date.getTime()) + dcCabinet.getName().hashCode();
		//生成HBase存储参数
		Map<String, String> map = new HashMap<>();
		map.put("station", dcCabinet.getStation().toString());
		map.put("ammeterName", dcCabinet.getAmmeterName());
		map.put("inverterName", dcCabinet.getInverterName());
		map.put("name", dcCabinet.getName());
		map.put("createTime", String.valueOf(date.getTime()));
		map.put("dcCabinetIns", JSONObject.toJSONString(dcCabinet.getDcCabinetIns()));
		map.put("dcCabinet", dcCabinet.getDcCabinet());
		//生成ES存储参数
		Map<String, Object> mapES = new HashMap<>();
		mapES.put("station", dcCabinet.getStation());
		mapES.put("ammeterName", dcCabinet.getAmmeterName());
		mapES.put("inverterName", dcCabinet.getInverterName());
		mapES.put("name", dcCabinet.getName());
		mapES.put("createTime", date.getTime());
		mapES.put("dcCabinetIns", dcCabinet.getDcCabinetIns());
		mapES.put("dcCabinet", Double.valueOf(dcCabinet.getDcCabinet()));
		mapES.put("rowKey", rowKey);
		//数据保存到HBase
		try {
			HBaseUtil.insertRowData(HBASE_TABLE, rowKey, FAMILY, map);
		} catch (Exception e) {
			System.err.println("直流柜数据保存HBase失败：" + e.getMessage());
			return;
		}
		//数据保存到ES
		try {
			//创建请求,并指定规则
			IndexRequest request = new IndexRequest("dc_cabinet");
			//将对象放入请求
			request.source(JSONObject.toJSONString(mapES), XContentType.JSON);
			//客户端发送请求,获取响应的结果
			restHighLevelClient.index(request, RequestOptions.DEFAULT);
		} catch (Exception e) {
			System.err.println("直流柜数据保存ES失败：" + e.getMessage());
		}
		//数据保存到Redis
		try {
			String key = dcCabinet.getStation() + "," + dcCabinet.getAmmeterName() + "," + dcCabinet.getInverterName() + "," + dcCabinet.getName();
			Boolean hasKey = redisTemplate.hasKey(key);
			if (hasKey != null && hasKey) redisTemplate.delete(key);
			redisTemplate.boundValueOps(key).set(JSONObject.toJSONString(dcCabinet));
		} catch (Exception e) {
			System.err.println("直流柜数据保存Redis失败：" + e.getMessage());
		}
	}
}
