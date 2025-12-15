package qrsoft.information.service;

import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.StationContractInput;
import qrsoft.information.dto.output.StationContractOutput;
import qrsoft.information.dto.page.StationContractPage;

public interface IStationContractService {

	/**
	 * 电站合同信息保存/修改
	 *
	 * @param input 电站合同信息
	 */
	void saveOrUpdate(StationContractInput input);

	/**
	 * 电站合同信息分页查询
	 *
	 * @param input 分页查询条件
	 * @return 分页查询结果
	 */
	ResultPage<StationContractOutput> pageByParam(StationContractPage input);

	/**
	 * 电站合同信息详情
	 *
	 * @param id 电站合同id
	 * @return 电站合同详情
	 */
	StationContractOutput detail(Integer id);

	/**
	 * 电站合同信息删除
	 *
	 * @param id 电站合同id
	 */
	void delete(Integer id);
}
