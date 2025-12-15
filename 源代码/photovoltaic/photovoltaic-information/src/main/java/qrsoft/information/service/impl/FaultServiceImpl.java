package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import qrsoft.common.constant.BaseConstant;
import qrsoft.common.constant.SparkConstant;
import qrsoft.common.entity.Fault;
import qrsoft.common.entity.Station;
import qrsoft.information.dto.output.FaultOutput;
import qrsoft.information.dto.page.FaultPage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.mapper.FaultMapper;
import qrsoft.information.mapper.StationMapper;
import qrsoft.information.service.IFaultService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FaultServiceImpl implements IFaultService {

	@Autowired
	private FaultMapper faultMapper;

	@Autowired
	private StationMapper stationMapper;

	/**
	 * 阈值异常记录分页查询
	 *
	 * @param input 阈值异常记录分页查询条件
	 * @return 阈值异常记录分页查询结果
	 */
	@Override
	public ResultPage<FaultOutput> pageByParam(FaultPage input) {
		//获取电站简略信息
		Station station = stationMapper.getSimpleById(BaseConstant.STATION);
		//构建查询条件
		QueryWrapper<Fault> query = new QueryWrapper<>();
		query.ge("fault_time", input.getStart()).le("fault_time", input.getEnd());
		if (input.getErrorLevel() != null) query.eq("fault_level", input.getErrorLevel());
		if (input.getErrorType() != null) {
			if (input.getErrorType() == BaseConstant.DEVICE_AMMETER) query.eq("device_type", SparkConstant.AMMETER);
			else if (input.getErrorType() == BaseConstant.DEVICE_INVERTER)
				query.eq("device_type", SparkConstant.INVERTER);
			else if (input.getErrorType() == BaseConstant.DEVICE_DC_CABINET)
				query.eq("device_type", SparkConstant.DC_CABINET);
			else if (input.getErrorType() == BaseConstant.DEVICE_COMBINER_BOX)
				query.eq("device_type", SparkConstant.COMBINER_BOX);
		}
		query.orderByDesc("fault_time");
		//构建分页条件
		Page<Fault> page = new Page<>(input.getPage(), input.getLimit());
		//获取查询结果
		Page<Fault> faultPage = faultMapper.selectPage(page, query);
		//数据结构转换
		ResultPage<FaultOutput> outputs = new ResultPage<>(faultPage);
		List<Fault> list = faultPage.getRecords();
		outputs.setList(list.stream().map(o -> FaultOutput.entityToOutput(o, station)).collect(Collectors.toList()));
		return outputs;
	}

	/**
	 * 阈值异常记录详情
	 *
	 * @param id 阈值异常记录id
	 * @return 阈值异常记录详情
	 */
	@Override
	public FaultOutput detail(Integer id) {
		Fault fault = faultMapper.selectById(id);
		if (fault == null) throw new RuntimeException("阈值异常记录不存在");
		//获取电站简略信息
		Station station = stationMapper.getSimpleById(BaseConstant.STATION);
		return FaultOutput.entityToOutput(fault, station);
	}
}
