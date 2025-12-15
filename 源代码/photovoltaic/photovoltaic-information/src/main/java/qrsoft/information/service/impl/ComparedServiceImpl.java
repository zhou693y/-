package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import qrsoft.common.entity.KWhAmmeter;
import qrsoft.common.entity.KWhInverter;
import qrsoft.common.util.DateUtil;
import qrsoft.information.dto.input.AmmeterInverterInput;
import qrsoft.information.dto.input.PredictRealityInput;
import qrsoft.information.dto.output.AmmeterInverterOutput;
import qrsoft.information.dto.output.PredictRealityOutput;
import qrsoft.information.mapper.KWhAmmeterMapper;
import qrsoft.information.mapper.KWhInverterMapper;
import qrsoft.information.service.IComparedService;

import java.math.BigDecimal;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ComparedServiceImpl implements IComparedService {

	@Autowired
	private KWhAmmeterMapper ammeterMapper;

	@Autowired
	private KWhInverterMapper inverterMapper;

	/**
	 * 电表/逆变器发电量对比
	 *
	 * @param input 电表/逆变器发电量对比参数
	 * @return 电表/逆变器发电量对比结果
	 */
	@Override
	public List<AmmeterInverterOutput> ammeterInverter(AmmeterInverterInput input) {
		//获取选择日期的电表数据
		List<KWhAmmeter> ammeters = ammeterMapper.selectList(new QueryWrapper<KWhAmmeter>().eq("power_date", input.getCheckDate()));
		if (ammeters.isEmpty()) return new ArrayList<>();
		//获取选择日期的逆变器数据
		List<KWhInverter> inverters = inverterMapper.selectList(new QueryWrapper<KWhInverter>().eq("power_date", input.getCheckDate()));
		//逆变器数据转换成Map<电表名称：逆变器数据>
		Map<String, KWhInverter> inverterMap = inverters.stream().collect(Collectors.toMap(KWhInverter::getAmmeter, Function.identity()));
		//生成返回数据
		List<AmmeterInverterOutput> outputs = new ArrayList<>();
		for (KWhAmmeter ammeter : ammeters) {
			AmmeterInverterOutput output = new AmmeterInverterOutput();
			output.setAmmeterName(ammeter.getAmmeter());
			output.setAmmeter(BigDecimal.valueOf(ammeter.getKwh()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
			output.setInverter(inverterMap.containsKey(ammeter.getAmmeter()) ? inverterMap.get(ammeter.getAmmeter()).getKwh() : 0D);
			output.setInverter(BigDecimal.valueOf(output.getInverter()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
			outputs.add(output);
		}
		return outputs;
	}

	/**
	 * 预计/实际发电量对比
	 *
	 * @param input 预计/实际发电量对比参数
	 * @return 预计/实际发电量对比结果
	 */
	@Override
	public List<PredictRealityOutput> predictReality(PredictRealityInput input) {
		//查询参数结束日期处理
		input.setEnd(DateUtil.addDay(input.getEnd(), 1));
		//获取时间段内的电表数据
		List<KWhAmmeter> ammeters = ammeterMapper.selectList(new QueryWrapper<KWhAmmeter>().ge("power_date", input.getStart()).lt("power_date", input.getEnd()));
		//电表数据按照日期分组并转换为Map<Date, List<KWhAmmeter>>
		Map<Date, List<KWhAmmeter>> ammeterMap = new HashMap<>();
		for (KWhAmmeter ammeter : ammeters) {
			List<KWhAmmeter> list = ammeterMap.containsKey(ammeter.getPowerDate()) ? ammeterMap.get(ammeter.getPowerDate()) : new ArrayList<>();
			list.add(ammeter);
			ammeterMap.put(ammeter.getPowerDate(), list);
		}
		//获取时间段内的逆变器数据
		List<KWhInverter> inverters = inverterMapper.selectList(new QueryWrapper<KWhInverter>().ge("power_date", input.getStart()).lt("power_date", input.getEnd()));
		//逆变器数据按照日期分组并转换为Map<Date, List<KWhInverter>>
		Map<Date, List<KWhInverter>> inverterMap = new HashMap<>();
		for (KWhInverter inverter : inverters) {
			List<KWhInverter> list = inverterMap.containsKey(inverter.getPowerDate()) ? inverterMap.get(inverter.getPowerDate()) : new ArrayList<>();
			list.add(inverter);
			inverterMap.put(inverter.getPowerDate(), list);
		}
		//封装返回数据
		List<PredictRealityOutput> outputs = new ArrayList<>();
		for (Map.Entry<Date, List<KWhAmmeter>> entry : ammeterMap.entrySet()) {
			PredictRealityOutput output = new PredictRealityOutput();
			output.setTime(entry.getKey());
			output.setReality(entry.getValue().stream().mapToDouble(KWhAmmeter::getKwh).sum());
			output.setReality(BigDecimal.valueOf(output.getReality()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
			output.setPredict(inverterMap.containsKey(entry.getKey()) ? inverterMap.get(entry.getKey()).stream().mapToDouble(KWhInverter::getKwh).sum() : 0D);
			output.setPredict(BigDecimal.valueOf(output.getPredict()).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
			outputs.add(output);
		}
		return outputs.stream().sorted(Comparator.comparing(PredictRealityOutput::getTime)).collect(Collectors.toList());
	}
}
