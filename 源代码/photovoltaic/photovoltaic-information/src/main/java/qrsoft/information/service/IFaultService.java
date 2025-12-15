package qrsoft.information.service;

import qrsoft.information.dto.output.FaultOutput;
import qrsoft.information.dto.page.FaultPage;
import qrsoft.information.dto.vo.ResultPage;

public interface IFaultService {

	/**
	 * 阈值异常记录分页查询
	 *
	 * @param input 阈值异常记录分页查询条件
	 * @return 阈值异常记录分页查询结果
	 */
	ResultPage<FaultOutput> pageByParam(FaultPage input);

	/**
	 * 阈值异常记录详情
	 *
	 * @param id 阈值异常记录id
	 * @return 阈值异常记录详情
	 */
	FaultOutput detail(Integer id);
}
