package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import qrsoft.common.entity.Log;
import qrsoft.common.util.DateUtil;
import qrsoft.common.util.SQLUtil;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.output.SysLogOutput;
import qrsoft.information.dto.output.SysUserSimpleOutput;
import qrsoft.information.dto.page.SysLogPage;
import qrsoft.information.mapper.SysLogMapper;
import qrsoft.information.mapper.SysUserMapper;
import qrsoft.information.service.ISysLogService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SysLogServiceImpl implements ISysLogService {

	@Autowired
	private SysLogMapper logMapper;

	@Autowired
	private SysUserMapper userMapper;

	/**
	 * 操作日志分页查询
	 *
	 * @param input 查询参数
	 * @return 操作日志分页查询结果
	 */
	@Override
	public ResultPage<SysLogOutput> pageByParam(SysLogPage input) {
		if (input.getEndTime() != null) input.setEndTime(DateUtil.addDay(input.getEndTime(), 1));
		QueryWrapper<Log> query = new QueryWrapper<>();
		// 查询条件
		if (StringUtils.isNotBlank(input.getUserName()))
			query.exists("select id from sys_user where id = log.user_id and true_name like '%" + SQLUtil.filter(input.getUserName()) + "%'");
		if (input.getStartTime() != null && input.getEndTime() == null) query.ge("submit_time", input.getStartTime());
		if (input.getStartTime() == null && input.getEndTime() != null) query.lt("submit_time", input.getEndTime());
		if (input.getStartTime() != null && input.getEndTime() != null)
			query.ge("submit_time", input.getStartTime()).lt("submit_time", input.getEndTime());
		query.orderByDesc("id");
		// 分页条件
		Page<Log> page = new Page<>(input.getPage(), input.getLimit());
		Page<Log> logPage = logMapper.selectPage(page, query);
		//类型转换
		ResultPage<SysLogOutput> output = new ResultPage<>(logPage);
		List<SysLogOutput> list = logPage.getRecords().stream().map(this::entityToOutput).collect(Collectors.toList());
		output.setList(list);
		return output;
	}

	/**
	 * 获取日志详情
	 *
	 * @param id 日志id
	 * @return 日志详情
	 */
	@Override
	public SysLogOutput detail(Integer id) {
		Log log = logMapper.selectById(id);
		if (log == null) throw new RuntimeException("日志不存在或已删除");
		return entityToOutput(log);
	}

	/**
	 * 日志实体转出参
	 *
	 * @param log 日志实体
	 * @return 日志出参
	 */
	private SysLogOutput entityToOutput(Log log) {
		SysLogOutput output = new SysLogOutput();
		output.setId(log.getId());
		output.setUserId(log.getUserId());
		output.setUser(SysUserSimpleOutput.entityToOutput(userMapper.getSimpleById(Integer.parseInt(log.getUserId()))));
		output.setAction(log.getAction());
		output.setSubmitTime(log.getSubmitTime());
		output.setContent(log.getContent());
		return output;
	}
}
