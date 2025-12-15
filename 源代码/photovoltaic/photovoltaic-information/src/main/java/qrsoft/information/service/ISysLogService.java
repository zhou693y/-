package qrsoft.information.service;

import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.output.SysLogOutput;
import qrsoft.information.dto.page.SysLogPage;

public interface ISysLogService {

	/**
	 * 操作日志分页查询
	 *
	 * @param input 查询参数
	 * @return 操作日志分页查询结果
	 */
	ResultPage<SysLogOutput> pageByParam(SysLogPage input);

	/**
	 * 获取日志详情
	 *
	 * @param id 日志id
	 * @return 日志详情
	 */
	SysLogOutput detail(Integer id);
}
