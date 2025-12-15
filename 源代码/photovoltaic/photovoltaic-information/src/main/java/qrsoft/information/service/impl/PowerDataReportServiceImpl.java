package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import qrsoft.common.entity.PowerDataReport;
import qrsoft.common.util.DateUtil;
import qrsoft.information.dto.input.PowerDataReportInput;
import qrsoft.information.dto.output.PowerDataReportOutput;
import qrsoft.information.dto.page.PowerDataReportPage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.mapper.PowerDataReportMapper;
import qrsoft.information.service.IPowerDataReportService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PowerDataReportServiceImpl implements IPowerDataReportService {

	@Autowired
	private PowerDataReportMapper dataReportMapper;

	/**
	 * 电站运行日报修改
	 *
	 * @param input 电站运行日报修改数据
	 */
	@Override
	@Transactional
	public void update(PowerDataReportInput input) {
		//获取原数据
		PowerDataReport dataReport = dataReportMapper.selectById(input.getId());
		if (dataReport == null) throw new RuntimeException("电站运行日报不存在");
		//数据转换
		PowerDataReportInput.inputToEntity(input, dataReport);
		//数据更新
		int i = dataReportMapper.updateById(dataReport);
		//数据更新验证
		if (i != 1) throw new RuntimeException("电站运行日报更新失败");
	}

	/**
	 * 电站运行日报分页查询
	 *
	 * @param input 电站运行日报分页查询参数
	 * @return 电站运行日报分页查询结果
	 */
	@Override
	public ResultPage<PowerDataReportOutput> pageByParam(PowerDataReportPage input) {
		//查询参数结束日期处理
		input.setEnd(DateUtil.addDay(input.getEnd(), 1));
		//构建MP查询参数
		QueryWrapper<PowerDataReport> query = new QueryWrapper<>();
		query.ge("report_date", input.getStart()).lt("report_date", input.getEnd());
		query.orderByDesc("id");
		//分页参数
		Page<PowerDataReport> page = new Page<>(input.getPage(), input.getLimit());
		Page<PowerDataReport> dataReportPage = dataReportMapper.selectPage(page, query);
		//数据转换
		ResultPage<PowerDataReportOutput> outputs = new ResultPage<>(dataReportPage);
		List<PowerDataReport> list = dataReportPage.getRecords();
		outputs.setList(list.stream().map(PowerDataReportOutput::entityToOutput).collect(Collectors.toList()));
		return outputs;
	}

	/**
	 * 电站运行日报详情
	 *
	 * @param id 电站运行日报id
	 * @return 电站运行日报详情
	 */
	@Override
	public PowerDataReportOutput detail(Integer id) {
		PowerDataReport dataReport = dataReportMapper.selectById(id);
		if (dataReport == null) throw new RuntimeException("电站运行日报不存在");
		return PowerDataReportOutput.entityToOutput(dataReport);
	}
}
