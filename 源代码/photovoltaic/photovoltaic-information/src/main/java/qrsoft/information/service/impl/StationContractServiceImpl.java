package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import qrsoft.common.entity.Station;
import qrsoft.common.entity.StationContract;
import qrsoft.common.util.DateUtil;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.StationContractInput;
import qrsoft.information.dto.output.StationContractOutput;
import qrsoft.information.dto.output.StationSimpleOutput;
import qrsoft.information.dto.page.StationContractPage;
import qrsoft.information.mapper.StationContractMapper;
import qrsoft.information.mapper.StationMapper;
import qrsoft.information.service.IStationContractService;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StationContractServiceImpl implements IStationContractService {

	@Autowired
	private StationContractMapper contractMapper;

	@Autowired
	private StationMapper stationMapper;

	/**
	 * 电站合同信息保存/修改
	 *
	 * @param input 电站合同信息
	 */
	@Override
	@Transactional
	public void saveOrUpdate(StationContractInput input) {
		if (input.getBeginDate().before(DateUtil.getToDayDate())) throw new RuntimeException("合同日期不能早于今天");
		Calendar calendar = Calendar.getInstance();
		//开始时间年份
		calendar.setTime(input.getBeginDate());
		int beginYear = calendar.get(Calendar.YEAR);
		//结束时间年份
		calendar.setTime(input.getEndDate());
		int endYear = calendar.get(Calendar.YEAR);
		if (beginYear != endYear) throw new RuntimeException("合同开始时间和结束时间不是同一年");
		//获取对应的实体
		StationContract contract = input.getId() == null ? new StationContract() : contractMapper.selectById(input.getId());
		if (input.getId() != null && contract == null) throw new RuntimeException("电站合同信息不存在或已删除");
		//根据合同编号统计数量
		Integer count = contractMapper.countByNo(input.getNo());
		//合同编号不能重复
		if (input.getId() == null && count != 0) throw new RuntimeException("合同编号已使用");
		if (input.getId() != null && !contract.getNo().equals(input.getNo()) && count != 0)
			throw new RuntimeException("合同编号已使用");
		//数据转换
		StationContractInput.inputToEntity(contract, input);
		if (input.getId() == null) contract.setCreateTime(new Date());
		//数据保存
		int i = input.getId() == null ? contractMapper.insert(contract) : contractMapper.updateById(contract);
		//保存验证
		if (i != 1) throw new RuntimeException("数据保存失败");
		calendar.setTime(new Date());
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.MILLISECOND, 0);
		//获取本年的开始时间
		calendar.set(calendar.get(Calendar.YEAR), Calendar.JANUARY, 1);
		Date begin = calendar.getTime();
		//获取本年的结束时间
		calendar.set(calendar.get(Calendar.YEAR), Calendar.DECEMBER, 31);
		Date end = calendar.getTime();
		//获取本电站今年的合同
		List<StationContract> list = contractMapper.getYearByStation(input.getStation(), begin, end);
		if (!list.isEmpty()) {
			//获取电站信息
			Station station = stationMapper.selectById(input.getStation());
			StationContract last = list.stream().max(Comparator.comparing(StationContract::getId)).get();
			Double all = list.stream().mapToDouble(StationContract::getContractPower).sum();
			//更新电站的年合同发电量、合同时间、协议效能比
			station.setContractPower(all);
			station.setContractTime(last.getCreateTime());
			station.setProtocolPr(last.getProtocolPr());
			stationMapper.updateById(station);
		}
	}

	/**
	 * 电站合同信息分页查询
	 *
	 * @param input 分页查询条件
	 * @return 分页查询结果
	 */
	@Override
	public ResultPage<StationContractOutput> pageByParam(StationContractPage input) {
		if (input.getEndDate() != null) input.setEndDate(DateUtil.addDay(input.getEndDate(), 1));
		QueryWrapper<StationContract> query = new QueryWrapper<>();
		//搜索条件
		if (input.getBeginDate() != null && input.getEndDate() == null) query.ge("end_date", input.getBeginDate());
		if (input.getBeginDate() == null && input.getEndDate() != null) query.lt("begin_date", input.getEndDate());
		if (input.getBeginDate() != null && input.getEndDate() != null)
			query.lt("begin_date", input.getEndDate()).ge("end_date", input.getBeginDate());
		query.orderByDesc("id");
		//分页条件
		Page<StationContract> page = new Page<>(input.getPage(), input.getLimit());
		//查询结果
		Page<StationContract> contractPage = contractMapper.selectPage(page, query);
		//结果数据转换封装
		ResultPage<StationContractOutput> outputs = new ResultPage<>(contractPage);
		List<StationContractOutput> list = contractPage.getRecords().stream().map(StationContractOutput::entityToOutput).collect(Collectors.toList());
		//电站简略信息map    id:电站简略信息
		Map<Integer, StationSimpleOutput> map = new HashMap<>();
		for (StationContractOutput output : list) {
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
	 * 电站合同信息详情
	 *
	 * @param id 电站合同id
	 * @return 电站合同详情
	 */
	@Override
	public StationContractOutput detail(Integer id) {
		//获取电站合同数据
		StationContract contract = contractMapper.selectById(id);
		if (contract == null) throw new RuntimeException("电站合同不存在或已删除");
		//获取电站简略信息
		Station station = stationMapper.getSimpleById(contract.getStation());
		//返回数据转换
		StationContractOutput output = StationContractOutput.entityToOutput(contract);
		if (station != null) output.setStationObj(StationSimpleOutput.entityToOutput(station));
		return output;
	}

	/**
	 * 电站合同信息删除
	 *
	 * @param id 电站合同id
	 */
	@Override
	@Transactional
	public void delete(Integer id) {
		int i = contractMapper.deleteById(id);
		if (i != 1) throw new RuntimeException("电站合同信息删除失败");
	}
}
