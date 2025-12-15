package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import qrsoft.common.entity.KWhStation;
import qrsoft.common.entity.LossKWh;
import qrsoft.common.entity.Station;
import qrsoft.common.util.SQLUtil;
import qrsoft.information.dto.input.LossKWhInput;
import qrsoft.information.dto.output.KWhStationSimpleOutput;
import qrsoft.information.dto.output.LossKWhOutput;
import qrsoft.information.dto.output.StationSimpleOutput;
import qrsoft.information.dto.page.LossKWhPage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.mapper.KWhStationMapper;
import qrsoft.information.mapper.LossKWhMapper;
import qrsoft.information.mapper.StationMapper;
import qrsoft.information.service.ILossKWhService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class LossKWhServiceImpl implements ILossKWhService {

	@Autowired
	private LossKWhMapper lossKWhMapper;

	@Autowired
	private StationMapper stationMapper;

	@Autowired
	private KWhStationMapper kWhStationMapper;

	/**
	 * 损失发电量数据保存修改
	 *
	 * @param input 损失发电量数据
	 */
	@Override
	@Transactional
	public void saveOrUpdate(LossKWhInput input) {
		//获取LossKWh对象
		LossKWh lossKWh = lossKWhMapper.selectById(input.getId());
		if (lossKWh == null) throw new RuntimeException("损失发电量数据不存在或已删除");
		//数据类型转换
		LossKWhInput.inputToEntity(input, lossKWh);
		//数据保存
		int i = lossKWhMapper.updateById(lossKWh);
		//数据保存验证
		if (i != 1) throw new RuntimeException("数据保存失败");
	}

	/**
	 * 损失发电量数据分页查询
	 *
	 * @param input 查询参数
	 * @return 损失发电量数据
	 */
	@Override
	public ResultPage<LossKWhOutput> pageByParam(LossKWhPage input) {
		QueryWrapper<LossKWh> query = new QueryWrapper<>();
		//查询条件
		if (input.getLossType() != null) query.eq("loss_type", input.getLossType());
		if (input.getFaultType() != null) query.eq("fault_type", input.getFaultType());
		if (StringUtils.isNotBlank(input.getLossDescription()))
			query.like("loss_description", SQLUtil.filter(input.getLossDescription()));
		if (input.getStart() != null && input.getEnd() == null) query.ge("loss_date", input.getStart());
		if (input.getStart() == null && input.getEnd() != null) query.le("loss_date", input.getEnd());
		if (input.getStart() != null && input.getEnd() != null)
			query.ge("loss_date", input.getStart()).le("loss_date", input.getEnd());
		query.orderByDesc("id");
		//分页条件
		Page<LossKWh> page = new Page<>(input.getPage(), input.getLimit());
		//拆查询结果
		Page<LossKWh> lossKWHPage = lossKWhMapper.selectPage(page, query);
		//数据转换
		ResultPage<LossKWhOutput> outputs = new ResultPage<>(lossKWHPage);
		List<LossKWhOutput> list = lossKWHPage.getRecords().stream().map(LossKWhOutput::entityToOutput).collect(Collectors.toList());
		//电站Map
		Map<Integer, StationSimpleOutput> stationMap = new HashMap<>();
		for (LossKWhOutput output : list) {
			if (stationMap.containsKey(output.getStation())) output.setStationObj(stationMap.get(output.getStation()));
			else {
				StationSimpleOutput station = StationSimpleOutput.entityToOutput(stationMapper.getSimpleById(output.getStation()));
				stationMap.put(output.getStation(), station);
				output.setStationObj(station);
			}
			//获取电站发电简略信息
			KWhStation kWhStation = kWhStationMapper.selectById(output.getKwhStation());
			output.setKwhStationObj(KWhStationSimpleOutput.entityToOutput(kWhStation));
		}
		outputs.setList(list);
		return outputs;
	}

	/**
	 * 根据id损失发电量信息详情
	 *
	 * @param id 损失发电量id
	 * @return 损失发电量信息详情
	 */
	@Override
	public LossKWhOutput detail(Integer id) {
		//根据id获取数据
		LossKWh lossKWh = lossKWhMapper.selectById(id);
		//判断数据是否为空
		if (lossKWh == null) throw new RuntimeException("发电量信息不存在或已删除");
		//数据类型转换
		LossKWhOutput output = LossKWhOutput.entityToOutput(lossKWh);
		//获取对应的电站信息
		Station station = stationMapper.getSimpleById(lossKWh.getStation());
		output.setStationObj(station == null ? null : StationSimpleOutput.entityToOutput(station));
		//获取电站发电简略信息
		KWhStation kWhStation = kWhStationMapper.selectById(output.getKwhStation());
		output.setKwhStationObj(KWhStationSimpleOutput.entityToOutput(kWhStation));
		return output;
	}

	/**
	 * 损失发电量信息删除
	 *
	 * @param id 损失发电量id
	 */
	@Override
	@Transactional
	public void delete(Integer id) {
		int i = lossKWhMapper.deleteById(id);
		if (i != 1) throw new RuntimeException("损失发电量信息删除失败");
	}
}
