package qrsoft.information.service;

import qrsoft.information.dto.input.AmmeterInverterInput;
import qrsoft.information.dto.input.PredictRealityInput;
import qrsoft.information.dto.output.AmmeterInverterOutput;
import qrsoft.information.dto.output.PredictRealityOutput;

import java.util.List;

public interface IComparedService {

	/**
	 * 电表/逆变器发电量对比
	 *
	 * @param input 电表/逆变器发电量对比参数
	 * @return 电表/逆变器发电量对比结果
	 */
	List<AmmeterInverterOutput> ammeterInverter(AmmeterInverterInput input);

	/**
	 * 预计/实际发电量对比
	 *
	 * @param input 预计/实际发电量对比参数
	 * @return 预计/实际发电量对比结果
	 */
	List<PredictRealityOutput> predictReality(PredictRealityInput input);
}
