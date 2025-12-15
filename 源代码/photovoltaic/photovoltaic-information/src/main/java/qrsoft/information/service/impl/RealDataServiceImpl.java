package qrsoft.information.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.unit.TimeValue;
import org.elasticsearch.common.xcontent.XContentType;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.rest.RestStatus;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.elasticsearch.search.aggregations.Aggregation;
import org.elasticsearch.search.aggregations.AggregationBuilder;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.Aggregations;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramAggregationBuilder;
import org.elasticsearch.search.aggregations.bucket.histogram.DateHistogramInterval;
import org.elasticsearch.search.aggregations.bucket.histogram.Histogram;
import org.elasticsearch.search.aggregations.bucket.terms.*;
import org.elasticsearch.search.aggregations.metrics.*;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.search.sort.SortOrder;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import qrsoft.common.entity.*;
import qrsoft.common.constant.BaseConstant;
import qrsoft.common.util.CollectionUtils;
import qrsoft.common.util.DateUtil;
import qrsoft.information.dto.output.*;
import qrsoft.information.dto.page.MonitorPage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.mapper.LossKWhMapper;
import qrsoft.information.mapper.StationDailyPowerMapper;
import qrsoft.information.mapper.StationDayMapper;
import qrsoft.information.service.IRealDataService;

import java.io.Console;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @ClassName RealDataServiceImpl
 * @Description
 * @Author zh
 * @Date 2021/4/13 9:24
 */
@Service
@Slf4j
public class RealDataServiceImpl implements IRealDataService {

	@Autowired
	private StationDailyPowerMapper dailyPowerMapper;

	@Autowired
	private LossKWhMapper lossKWhMapper;

	@Autowired
	private StringRedisTemplate redisTemplate;

	@Autowired
	private RestHighLevelClient restHighLevelClient;

	/**
	 * @param input:
	 * @Description 设备实时数据查询(设备历史数据查询)
	 * @Date 2021/4/13 11:34
	 * @return: qrsoft.information.dto.vo.ResultPage<qrsoft.information.dto.output.DeviceRealTimeOutput>
	 **/
	@Override
	public List<DeviceRealTimeOutput> pageHistory(MonitorPage input) {
		List<DeviceRealTimeOutput> dataList = new ArrayList<>();
		//获取查询日期
		Date startDate = input.getStartDate();
		Date endDate;
		String format;
		//设置分组日期间隔类型
		DateHistogramInterval interval;
		if (input.getDateType() == BaseConstant.DATE_DAY) {
			interval = DateHistogramInterval.DAY;
			endDate = DateUtil.addDay(input.getEndDate(), 1);
			format = "yyyy-MM-dd";
		} else if (input.getDateType() == BaseConstant.DATE_MONTH) {
			interval = DateHistogramInterval.MONTH;
			endDate = DateUtil.addMonth(input.getEndDate(), 1);
			format = "yyyy-MM";
		} else {
			interval = DateHistogramInterval.YEAR;
			endDate = DateUtil.addYear(input.getEndDate(), 1);
			format = "yyyy";
		}

		//获取索引名称
		String indexName = getIndexName(input.getType());
		String valueName = getValueName(input.getType());
		SearchRequest request = new SearchRequest(indexName);

		//构建搜索条件
		SearchSourceBuilder builder = new SearchSourceBuilder();

		//多条件查询
		BoolQueryBuilder queryBuilder = QueryBuilders.boolQuery();
		//根据设备名称查询
		queryBuilder.filter(QueryBuilders.termsQuery("name.keyword", input.getDevices()));
		//根据日期查询
		queryBuilder.filter(QueryBuilders.rangeQuery("createTime").from(startDate.getTime()).to(endDate.getTime()).includeLower(true).includeUpper(true));

		//根据日期排序
		builder.sort("createTime", SortOrder.ASC);
		builder.trackTotalHits(true);
		builder.timeout(new TimeValue(60, TimeUnit.SECONDS));
		builder.query(queryBuilder);
		builder.size(0);

		//根据时间分组
		DateHistogramAggregationBuilder agg1 = AggregationBuilders.dateHistogram("mycreateTime")
				.calendarInterval(interval).minDocCount(0).field("createTime").offset("-8h");
		//根据名称分组
		TermsAggregationBuilder agg2 = AggregationBuilders.terms("myname").field("name.keyword").size(Integer.MAX_VALUE);

		AggregationBuilder agg3;
		AggregationBuilder agg4;
		if (input.getType() != BaseConstant.DEVICE_AMMETER) {
			//求和
			agg3 = AggregationBuilders.sum("myammeter").field(valueName);
			builder.aggregation(agg1.subAggregation(agg2.subAggregation(agg3)));
		} else {
			//求差
			agg3 = AggregationBuilders.max("MaxAmmeter").field("ammeter");
			agg4 = AggregationBuilders.min("MinAmmeter").field("ammeter");
			builder.aggregation(agg1.subAggregation(agg2.subAggregation(agg3).subAggregation(agg4)));
		}

		request.source(builder);
		System.out.println(builder);
		SearchResponse response = null;
		try {
			response = restHighLevelClient.search(request, RequestOptions.DEFAULT);
			if (response.status() == RestStatus.OK) {
				Aggregations aggregations = response.getAggregations();
				Aggregation mycreateTime = aggregations.get("mycreateTime");

				List<? extends Histogram.Bucket> buckets = ((Histogram) mycreateTime).getBuckets();
				buckets.forEach(item -> {
					Aggregations aggregations1 = item.getAggregations();
					ParsedStringTerms myname = aggregations1.get("myname");
					List<? extends Terms.Bucket> mynameBuckets = myname.getBuckets();
					mynameBuckets.forEach(it -> {
						DeviceRealTimeOutput output = new DeviceRealTimeOutput();
						SimpleDateFormat sdf = new SimpleDateFormat(format);
						DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
						output.setDate(((ZonedDateTime) item.getKey()).withZoneSameInstant(ZoneId.of("Asia/Shanghai")).format(formatter));
						output.setName(it.getKeyAsString());
						if (input.getType() != BaseConstant.DEVICE_AMMETER) {
							Sum myammeter = it.getAggregations().get("myammeter");
							BigDecimal bd = new BigDecimal(myammeter.getValue());
							output.setValue(bd.setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
						} else {
							Max myammeter = it.getAggregations().get("MaxAmmeter");
							BigDecimal bd = new BigDecimal(myammeter.getValue());

							Min minammeter = it.getAggregations().get("MinAmmeter");
							BigDecimal min = new BigDecimal(minammeter.getValue());
							BigDecimal value = bd.subtract(min);
							output.setValue(value.setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
						}
						dataList.add(output);
					});
				});
			}
		} catch (IOException e) {
			System.err.println("获取ES电表数据失败：" + e.getMessage());
			e.printStackTrace();
		}
		return dataList;
	}

	/**
	 * @param input:
	 * @Description 电站发电量查询（电站天发电量查询）
	 * @Date 2021/4/13 11:34
	 * @return: qrsoft.information.dto.vo.ResultPage<qrsoft.information.dto.output.StationDayHistoryOutput>
	 **/
	@Override
	public ResultPage<StationDailyPowerOutput> pageStationPower(MonitorPage input) {
		QueryWrapper<StationDailyPower> query = new QueryWrapper<>();

		//查询条件
		if (input.getStartDate() != null && input.getEndDate() != null) {
			query.between("power_date", DateUtil.beforeDay(input.getStartDate(), 1), input.getEndDate());
		}

		// 倒序
		query.orderByAsc("power_date");

		//分页条件
		Page<StationDailyPower> page = new Page<>(input.getPage(), input.getLimit());
		//拆查询结果
		Page<StationDailyPower> stationPage = dailyPowerMapper.selectPage(page, query);
		//数据转换
		ResultPage<StationDailyPowerOutput> outputs = new ResultPage<>(stationPage);
		List<StationDailyPowerOutput> list = stationPage.getRecords().stream().map(item -> {
			StationDailyPowerOutput output = new StationDailyPowerOutput();
			//为对象赋值
			BeanUtils.copyProperties(item, output);
			//获取损失发电量
			double lossKwh = lossKWhMapper.selectList(new QueryWrapper<LossKWh>().eq("loss_date", item.getPowerDate()))
					.stream().mapToDouble(LossKWh::getLossKwh).sum();
			output.setLossKwh(BigDecimal.valueOf(lossKwh).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
			return output;
		}).collect(Collectors.toList());

		outputs.setList(list);
		return outputs;
	}

	/**
	 * @Description 逆变器实时数据监控
	 * @Date 2021/4/13 11:35
	 * @return: qrsoft.information.dto.vo.ResultPage<qrsoft.information.dto.output.InverterOutput>
	 **/
	@Override
	public List<InverterOutput> getInverterData() {
		List<InverterOutput> list = new ArrayList<>();
		for (int i = 0; i < BaseConstant.inverterList.length; i++) {
			//从redis获取数据 key以逆变器名称结尾
			Set<String> keys = redisTemplate.keys("*" + BaseConstant.inverterList[i]);
			int finalI = i;
			keys.forEach(item -> {
				String value = redisTemplate.opsForValue().get(item);
				JSONObject jsonObject = JSONObject.parseObject(value);
				DataInverter inverter = JSONObject.toJavaObject(jsonObject, DataInverter.class);
				InverterOutput output = new InverterOutput();
				output.setName(BaseConstant.inverterList[finalI]);
				output.setCreateTime(inverter.getCreateTime());
				output.setDc(BigDecimal.valueOf(Double.parseDouble(inverter.getDcCabinet())).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
				output.setDcVoltage(BaseConstant.VOLTAGE);
				output.setDcPower(String.format("%.2f", Double.parseDouble(inverter.getDcCabinet()) * Double.parseDouble(BaseConstant.VOLTAGE)));
				output.setDailyPower(BigDecimal.valueOf(Double.parseDouble(inverter.getInverter())).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
				list.add(output);
			});
		}
		return list;
	}

	/**
	 * @Description 汇流箱实时数据监控
	 * @Date 2021/4/13 11:35
	 * @return: qrsoft.information.dto.vo.ResultPage<qrsoft.information.dto.output.CombinerBoxOutput>
	 **/
	@Override
	public Map<String, List<CombinerBoxOutput>> getCombinerBoxData() {
		Map<String, List<CombinerBoxOutput>> resultMap = new HashMap<>();
		//从redis获取数据，key以汇流箱名称结尾
		try {
			for (int i = 0; i < BaseConstant.inverterList.length; i++) {
				List<CombinerBoxOutput> combinerBoxList = new ArrayList<>();
				for (int j = 0; j < BaseConstant.combinerBoxList[i].length; j++) {
					Set<String> keys = redisTemplate.keys("*" + BaseConstant.combinerBoxList[i][j]);
					keys.forEach(item -> {
						String value = redisTemplate.opsForValue().get(item);
						JSONObject jsonObject = JSONObject.parseObject(value);
						DataCombinerBox combinerBox = JSONObject.toJavaObject(jsonObject, DataCombinerBox.class);
						combinerBoxList.add(CombinerBoxOutput.entityToOutput(combinerBox));
					});
				}
				resultMap.put(BaseConstant.inverterList[i], combinerBoxList);
			}
		} catch (Exception e) {
			System.err.println("从redis获取数据失败" + e.getMessage());
		}
		return resultMap;
	}

	/**
	 * @Description 电表实时数据监控
	 * @Date 2021/4/13 11:35
	 * @return: qrsoft.information.dto.vo.ResultPage<qrsoft.information.dto.output.MeterOutput>
	 **/
	@Override
	public List<MeterOutput> getMeterData() {
		List<MeterOutput> list = new ArrayList<>();
		for (int i = 0; i < BaseConstant.ammeterList.length; i++) {
			//从redis获取数据 key以电表名称结尾
			Set<String> keys = redisTemplate.keys("*" + BaseConstant.ammeterList[i]);
			int finalI = i;
			keys.forEach(item -> {
				String value = redisTemplate.opsForValue().get(item);
				JSONObject jsonObject = JSONObject.parseObject(value);
				DataAmmeter meter = JSONObject.toJavaObject(jsonObject, DataAmmeter.class);
				MeterOutput output = new MeterOutput();
				output.setName(BaseConstant.ammeterList[finalI]);
				output.setCreateTime(meter.getCreateTime());
				output.setDailyPower(BigDecimal.valueOf(Double.parseDouble(meter.getAmmeter())).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
				list.add(output);
			});
		}
		return list;
	}

	/**
	 * @param deviceType:
	 * @Description 获取设备es索引
	 * @Date 2021/4/22 10:37
	 * @return: java.lang.String
	 **/
	private String getIndexName(Integer deviceType) {
		String index;
		switch (deviceType) {
			case BaseConstant.DEVICE_INVERTER:
				index = "inverter";
				break;
			case BaseConstant.DEVICE_COMBINER_BOX:
				index = "combiner_box";
				break;
			case BaseConstant.DEVICE_DC_CABINET:
				index = "dc_cabinet";
				break;
			default:
				index = "ammeter";
				break;
		}
		return index;
	}

	private String getValueName(Integer deviceType) {
		String index;
		switch (deviceType) {
			case BaseConstant.DEVICE_INVERTER:
				index = "inverter";
				break;
			case BaseConstant.DEVICE_COMBINER_BOX:
				index = "combinerBox";
				break;
			case BaseConstant.DEVICE_DC_CABINET:
				index = "dcCabinet";
				break;
			default:
				index = "ammeter";
				break;
		}
		return index;
	}
}
