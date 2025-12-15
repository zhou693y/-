package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.client.core.CountRequest;
import org.elasticsearch.client.core.CountResponse;
import org.elasticsearch.common.unit.TimeValue;
import org.elasticsearch.index.query.QueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import qrsoft.common.entity.KWhAmmeter;
import qrsoft.common.entity.KWhInverter;
import qrsoft.common.entity.Weather;
import qrsoft.common.util.DateUtil;
import qrsoft.information.dto.input.CombinerBoxDisperseInput;
import qrsoft.information.dto.input.InverterDisperseInput;
import qrsoft.information.dto.output.*;
import qrsoft.information.mapper.KWhAmmeterMapper;
import qrsoft.information.mapper.KWhInverterMapper;
import qrsoft.information.mapper.WeatherMapper;
import qrsoft.information.service.IDisperseService;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class DisperseServiceImpl implements IDisperseService {

	@Autowired
	private KWhInverterMapper inverterMapper;

	@Autowired
	private KWhAmmeterMapper ammeterMapper;

	@Autowired
	private WeatherMapper weatherMapper;

	@Autowired
	private RestHighLevelClient restHighLevelClient;

	/**
	 * 逆变器离散率分析
	 *
	 * @param input 逆变器离散率分析条件
	 * @return 逆变器离散率分析结果
	 */
	@Override
	public InverterDisperseOutput inverterDisperse(InverterDisperseInput input) {
		InverterDisperseOutput output = new InverterDisperseOutput();
		//获取查询日期的逆变器的发电数据
		List<KWhInverter> inverters = inverterMapper.selectList(new QueryWrapper<KWhInverter>().eq("power_date", input.getTime()));
		//获取查询日期的电表的发电数据
		List<KWhAmmeter> ammeters = ammeterMapper.selectList(new QueryWrapper<KWhAmmeter>().eq("power_date", input.getTime()));
		//获取天气数据
		Date end = DateUtil.addDay(input.getTime(), 1);
		List<Weather> weatherList = weatherMapper.selectList(new QueryWrapper<Weather>().ge("weather_time", input.getTime()).lt("weather_time", end));
		//电表数据生成Map<电表名称：电表数据>
		Map<String, KWhAmmeter> ammeterMap = ammeters.stream().collect(Collectors.toMap(KWhAmmeter::getAmmeter, Function.identity()));
		output.setKwhInverter(inverters.stream().map(o -> KWhInverterOutput.entityToOutput(o, ammeterMap.get(o.getAmmeter()).getKwh())).collect(Collectors.toList()));
		//平均发电量
		output.setAverageKWh(inverters.stream().collect(Collectors.averagingDouble(KWhInverter::getKwh)));
		output.setAverageKWh(BigDecimal.valueOf(output.getAverageKWh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
		//离散率
		output.setStandardDeviation(inverters.isEmpty() ? 0D : standardDeviation(inverters.stream().map(KWhInverter::getKwh).collect(Collectors.toList())));
		output.setStandardDeviation(BigDecimal.valueOf(output.getStandardDeviation()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
		//总发电量
		output.setAllKWh(inverters.stream().mapToDouble(KWhInverter::getKwh).sum());
		output.setAllKWh(BigDecimal.valueOf(output.getAllKWh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
		//当日辐照
		output.setIrradiance(weatherList.stream().mapToDouble(Weather::getIrradiance).sum());
		output.setIrradiance(BigDecimal.valueOf(output.getIrradiance()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
		//平均发电效率
		output.setAveragePowerRatio(output.getKwhInverter().stream().collect(Collectors.averagingDouble(KWhInverterOutput::getPowerRatio)));
		output.setAveragePowerRatio(BigDecimal.valueOf(output.getAveragePowerRatio()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
		return output;
	}

	/**
	 * 汇流箱离散率分析
	 *
	 * @param input 汇流箱离散率分析条件
	 * @return 汇流箱离散率分析结果
	 */
	@Override
	public List<CombinerBoxDisperseOutput> combinerBoxDisperse(CombinerBoxDisperseInput input) {
		input.setEnd(DateUtil.addDay(input.getEnd(), 1));
		SearchHits hits;
		try {
			//构建查询条件
			QueryBuilder query = QueryBuilders.rangeQuery("createTime").from(input.getStart().getTime()).to(input.getEnd().getTime()).includeLower(true).includeUpper(true);
			//统计符合条件的数据数量
			CountRequest countRequest = new CountRequest("combiner_box");
			countRequest.query(query);
			CountResponse countResponse = restHighLevelClient.count(countRequest, RequestOptions.DEFAULT);
			Long count = countResponse.getCount();
			//符合条件的数据数量为0，返回null
			if (count.equals(0L)) return null;
			//构建查询条件
			SearchRequest searchRequest = new SearchRequest("combiner_box");
			SearchSourceBuilder builder = new SearchSourceBuilder()
					.query(query)
					.size(Math.toIntExact(count))
					.trackTotalHits(true)
					.timeout(new TimeValue(60, TimeUnit.SECONDS));
			searchRequest.source(builder);
			//获取查询数据
			SearchResponse response = restHighLevelClient.search(searchRequest, RequestOptions.DEFAULT);
			hits = response.getHits();
		} catch (Exception e) {
			System.err.println(e.getMessage());
			throw new RuntimeException("es查询失败");
		}
		List<SearchHit> hitList = Arrays.stream(hits.getHits()).collect(Collectors.toList());
		//汇流箱结果数据转换成Map<String, Object>
		List<Map<String, Object>> list = hitList.parallelStream().map(SearchHit::getSourceAsMap).collect(Collectors.toList());
		//汇流箱结果根据createTime的日期分组
		Map<Date, List<Map<String, Object>>> map = new HashMap<>();
		Calendar calendar = Calendar.getInstance();
		Date key;
		for (Map<String, Object> objectMap : list) {
			key = new Date(Long.parseLong(String.valueOf(objectMap.get("createTime"))));
			calendar.setTime(key);
			calendar.set(Calendar.HOUR_OF_DAY, 0);
			calendar.set(Calendar.MINUTE, 0);
			calendar.set(Calendar.SECOND, 0);
			calendar.set(Calendar.MILLISECOND, 0);
			key = calendar.getTime();
			List<Map<String, Object>> maps = map.containsKey(key) ? map.get(key) : new ArrayList<>();
			maps.add(objectMap);
			map.put(key, maps);
		}
		return combinerBoxDisperseEntityToOutput(map);
	}

	/**
	 * 汇流箱分组数据转汇流箱离散率分析出参
	 *
	 * @param map 汇流箱分组数据
	 * @return 汇流箱离散率分析出参
	 */
	private List<CombinerBoxDisperseOutput> combinerBoxDisperseEntityToOutput(Map<Date, List<Map<String, Object>>> map) {
		List<CombinerBoxDisperseOutput> list = new ArrayList<>(64);
		for (Map.Entry<Date, List<Map<String, Object>>> entry : map.entrySet()) {
			CombinerBoxDisperseOutput output = new CombinerBoxDisperseOutput();
			output.setTime(entry.getKey());
			output.setDataList(new ArrayList<>());
			//每天的数据根据逆变器名称分组Map<String,List<Map<String, Object>>>
			Map<String, List<Map<String, Object>>> combinerBoxMap = new HashMap<>();
			for (Map<String, Object> dateMap : entry.getValue()) {
				String key = String.valueOf(dateMap.get("name"));
				List<Map<String, Object>> maps = combinerBoxMap.containsKey(key) ? combinerBoxMap.get(key) : new ArrayList<>();
				maps.add(dateMap);
				combinerBoxMap.put(key, maps);
			}
			//combinerBoxMap转换成结果数据
			for (Map.Entry<String, List<Map<String, Object>>> dataEntry : combinerBoxMap.entrySet()) {
				CombinerBoxDisperseData data = new CombinerBoxDisperseData();
				data.setCombinerBox(dataEntry.getKey());
				List<Double> combinerBoxData = dataEntry.getValue().stream().map(o -> (double) o.get("combinerBox")).collect(Collectors.toList());
				if (combinerBoxData.isEmpty()) {
					data.setKwh(0D);
					data.setStandardDeviation(0D);
				} else {
					data.setKwh(combinerBoxData.stream().mapToDouble(Double::doubleValue).sum());
					data.setKwh(BigDecimal.valueOf(data.getKwh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
					data.setStandardDeviation(standardDeviation(combinerBoxData));
					data.setStandardDeviation(BigDecimal.valueOf(data.getStandardDeviation()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
				}
				output.getDataList().add(data);
			}
			list.add(output);
		}
		return list.stream().sorted(Comparator.comparing(CombinerBoxDisperseOutput::getTime)).collect(Collectors.toList());
	}

	/**
	 * 计算标准差
	 *
	 * @param data 求标准差的数据
	 * @return 标准差
	 */
	private Double standardDeviation(List<Double> data) {
		//求平均值
		Double average = data.stream().collect(Collectors.averagingDouble(Double::doubleValue));
		//计算方差
		double variance = data.stream().mapToDouble(o -> Math.pow((o - average), 2)).sum();
		//计算平均方差
		double meanVariance = BigDecimal.valueOf(variance).divide(BigDecimal.valueOf(data.size()), 6, BigDecimal.ROUND_HALF_UP).doubleValue();
		//计算标准差
		return Math.sqrt(meanVariance);
	}
}
