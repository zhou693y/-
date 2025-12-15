package qrsoft.information.service;

import qrsoft.information.dto.input.CombinerBoxDisperseInput;
import qrsoft.information.dto.input.InverterDisperseInput;
import qrsoft.information.dto.output.CombinerBoxDisperseOutput;
import qrsoft.information.dto.output.InverterDisperseOutput;

import java.util.List;

public interface IDisperseService {

	/**
	 * 逆变器离散率分析
	 *
	 * @param input 逆变器离散率分析条件
	 * @return 逆变器离散率分析结果
	 */
	InverterDisperseOutput inverterDisperse(InverterDisperseInput input);

	/**
	 * 汇流箱离散率分析
	 *
	 * @param input 汇流箱离散率分析条件
	 * @return 汇流箱离散率分析结果
	 */
	List<CombinerBoxDisperseOutput> combinerBoxDisperse(CombinerBoxDisperseInput input);
}
