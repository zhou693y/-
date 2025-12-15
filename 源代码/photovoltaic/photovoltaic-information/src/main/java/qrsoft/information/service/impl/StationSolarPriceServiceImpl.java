package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import qrsoft.common.entity.Station;
import qrsoft.common.entity.StationSolarPrice;
import qrsoft.common.util.DateUtil;
import qrsoft.common.util.SQLUtil;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.StationSolarPriceInput;
import qrsoft.information.dto.output.StationSimpleOutput;
import qrsoft.information.dto.output.StationSolarPriceOutput;
import qrsoft.information.dto.page.StationSolarPricePage;
import qrsoft.information.mapper.StationMapper;
import qrsoft.information.mapper.StationSolarPriceMapper;
import qrsoft.information.service.IStationSolarPriceService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StationSolarPriceServiceImpl implements IStationSolarPriceService {

	@Autowired
	private StationSolarPriceMapper priceMapper;

	@Autowired
	private StationMapper stationMapper;

	/**
	 * 电站电价保存/修改
	 *
	 * @param input 电站电价信息
	 */
	@Override
	@Transactional
	public void saveOrUpdate(StationSolarPriceInput input) {
		if (input.getBeginDate().before(DateUtil.getToDayDate())) throw new RuntimeException("实施日期不能早于今天");
		//获取电站电价实体类
		StationSolarPrice price = input.getId() == null ? new StationSolarPrice() : priceMapper.selectById(input.getId());
		if (input.getId() != null && price == null) throw new RuntimeException("电站电价信息不存在或已删除");
		//根据电站电价设置统计本电站电价数量
		Integer count = priceMapper.countByStationAndBeginDate(input.getStation(), input.getBeginDate());
		//新增
		if (input.getId() == null && count != 0) throw new RuntimeException("本电站在本实施日期已存在电价");
		//修改
		if (input.getId() != null && !price.getBeginDate().equals(input.getBeginDate()) && count != 0)
			throw new RuntimeException("本电站在本实施日期已存在电价");
		//入参转实体类
		StationSolarPriceInput.inputToEntity(price, input);
		//数据保存
		int i = input.getId() == null ? priceMapper.insert(price) : priceMapper.updateById(price);
		//保存验证
		if (i != 1) throw new RuntimeException("数据保存失败");
	}

	/**
	 * 电站电价分页查询
	 *
	 * @param input 电站电价分页查询条件
	 * @return 电站电价分页查询结果
	 */
	@Override
	public ResultPage<StationSolarPriceOutput> pageByParam(StationSolarPricePage input) {
		//实施日期(结束)处理
		if (input.getEnd() != null) input.setEnd(DateUtil.addDay(input.getEnd(), 1));
		QueryWrapper<StationSolarPrice> query = new QueryWrapper<>();
		//查询条件
		if (input.getStart() != null && input.getEnd() == null) query.ge("begin_date", input.getStart());
		if (input.getStart() == null && input.getEnd() != null) query.lt("begin_date", input.getEnd());
		if (input.getStart() != null && input.getEnd() != null)
			query.ge("begin_date", input.getStart()).lt("begin_date", input.getEnd());
		if (StringUtils.isNotBlank(input.getStation()))
			query.exists("select id from station where id = station_solar_price.station and name like '%"
					+ SQLUtil.filter(input.getStation()) + "%'");
		query.orderByDesc("id");
		//分页条件
		Page<StationSolarPrice> page = new Page<>(input.getPage(), input.getLimit());
		//查询结果
		Page<StationSolarPrice> pricePage = priceMapper.selectPage(page, query);
		//结果数据封装转换
		ResultPage<StationSolarPriceOutput> outputs = new ResultPage<>(pricePage);
		List<StationSolarPriceOutput> list = pricePage.getRecords().stream().map(StationSolarPriceOutput::entityToOutput).collect(Collectors.toList());
		//电站Map id:电站简略信息
		Map<Integer, StationSimpleOutput> map = new HashMap<>();
		for (StationSolarPriceOutput output : list) {
			//map不存在该电站简略信息
			if (!map.containsKey(output.getStation())) {
				//获取该电站的简略信息并放入map
				Station station = stationMapper.getSimpleById(output.getStation());
				map.put(output.getStation(), station == null ? null : StationSimpleOutput.entityToOutput(station));
			}
			output.setStationObj(map.get(output.getStation()));
		}
		outputs.setList(list);
		return outputs;
	}

	/**
	 * 电站电价详情
	 *
	 * @param id 电站电价id
	 * @return 电站电价详情
	 */
	@Override
	public StationSolarPriceOutput detail(Integer id) {
		//获取电站电价信息
		StationSolarPrice price = priceMapper.selectById(id);
		if (price == null) throw new RuntimeException("电站电价信息已删除或不存在");
		//数据转换
		StationSolarPriceOutput output = StationSolarPriceOutput.entityToOutput(price);
		//获取相应电站信息
		Station station = stationMapper.getSimpleById(output.getStation());
		if (station != null) output.setStationObj(StationSimpleOutput.entityToOutput(station));
		return output;
	}

	/**
	 * 电站电价删除
	 *
	 * @param id 电站电价id
	 */
	@Override
	@Transactional
	public void delete(Integer id) {
		int i = priceMapper.deleteById(id);
		//删除验证
		if (i != 1) throw new RuntimeException("电站电价删除失败");
	}
}
