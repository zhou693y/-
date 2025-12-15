package qrsoft.information.service;

import qrsoft.information.dto.input.LossKWhInput;
import qrsoft.information.dto.output.LossKWhOutput;
import qrsoft.information.dto.page.LossKWhPage;
import qrsoft.information.dto.vo.ResultPage;

public interface ILossKWhService {

	/**
	 * 损失发电量数据保存修改
	 *
	 * @param input 损失发电量数据
	 */
	void saveOrUpdate(LossKWhInput input);

	/**
	 * 损失发电量数据分页查询
	 *
	 * @param input 查询参数
	 * @return 损失发电量数据
	 */
	ResultPage<LossKWhOutput> pageByParam(LossKWhPage input);

	/**
	 * 根据id损失发电量信息详情
	 *
	 * @param id 损失发电量id
	 * @return 损失发电量信息详情
	 */
	LossKWhOutput detail(Integer id);

	/**
	 * 损失发电量信息删除
	 *
	 * @param id 损失发电量id
	 */
	void delete(Integer id);
}
