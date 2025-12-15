package qrsoft.information.service;

import qrsoft.information.dto.input.PowerDataReportInput;
import qrsoft.information.dto.output.PowerDataReportOutput;
import qrsoft.information.dto.page.PowerDataReportPage;
import qrsoft.information.dto.vo.ResultPage;

public interface IPowerDataReportService {

	/**
	 * 电站运行日报修改
	 *
	 * @param input 电站运行日报修改数据
	 */
	void update(PowerDataReportInput input);

	/**
	 * 电站运行日报分页查询
	 *
	 * @param input 电站运行日报分页查询参数
	 * @return 电站运行日报分页查询结果
	 */
	ResultPage<PowerDataReportOutput> pageByParam(PowerDataReportPage input);

	/**
	 * 电站运行日报详情
	 *
	 * @param id 电站运行日报id
	 * @return 电站运行日报详情
	 */
	PowerDataReportOutput detail(Integer id);
}
