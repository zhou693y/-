package qrsoft.information.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import qrsoft.common.entity.Station;
import qrsoft.common.entity.SysUser;
import qrsoft.common.entity.Threshold;
import qrsoft.common.entity.WorkOrder;
import qrsoft.common.util.SQLUtil;
import qrsoft.information.dto.input.ThresholdInput;
import qrsoft.information.dto.output.StationSimpleOutput;
import qrsoft.information.dto.output.SysUserSimpleOutput;
import qrsoft.information.dto.output.ThresholdOutput;
import qrsoft.information.dto.output.WorkOrderOutput;
import qrsoft.information.dto.page.ThresholdPage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.mapper.ThresholdMapper;
import qrsoft.information.service.IThresholdService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @ClassName ThresholdServiceImpl
 * @Description
 * @Author zh
 * @Date 2021/4/13 9:31
 */
@Service
public class ThresholdServiceImpl implements IThresholdService {

	@Autowired
	private ThresholdMapper thresholdMapper;

	/**
	 * @param input:
	 * @Description 阈值分页查询
	 * @Date 2021/4/13 10:09
	 * @return: qrsoft.information.dto.vo.ResultPage<qrsoft.information.dto.output.ThresholdOutput>
	 **/
	@Override
	public ResultPage<ThresholdOutput> pageByParam(ThresholdPage input) {
		QueryWrapper<Threshold> query = new QueryWrapper<>();
		//查询列表字段
		query.select("id", "classification", "type");

		if (input.getClassification() != null)
			query.eq("classification", input.getClassification());

		if (input.getType() != null)
			query.eq("type", input.getType());

		query.orderByDesc("id");
		//分页条件
		Page<Threshold> page = new Page<>(input.getPage(), input.getLimit());
		//拆查询结果
		Page<Threshold> thresholdPage = thresholdMapper.selectPage(page, query);
		//数据转换
		ResultPage<ThresholdOutput> outputs = new ResultPage<>(thresholdPage);
		List<ThresholdOutput> list = thresholdPage.getRecords().stream().map(ThresholdOutput::entityToOutput).collect(Collectors.toList());

		outputs.setList(list);
		return outputs;
	}

	/**
	 * @param input:
	 * @Description 保存阈值
	 * @Date 2021/4/13 10:09
	 * @return: void
	 **/
	@Override
	public void saveOrUpdate(ThresholdInput input) {
		Threshold threshold = input.getId() != null ? thresholdMapper.selectById(input.getId()) : new Threshold();
		if (threshold == null)
			throw new RuntimeException("阈值信息不存在或已被删除，请重试！");
		Threshold shold = thresholdMapper.selectOne(new QueryWrapper<Threshold>().eq("type", input.getType()));
		if (shold != null && shold.getId() != input.getId())
			throw new RuntimeException("该报警类型在此电站下已存在,请重新选择！");

		//为对象赋值
		BeanUtils.copyProperties(input, threshold);
		//数据保存
		int i = input.getId() == null ? thresholdMapper.insert(threshold) : thresholdMapper.updateById(threshold);
		//数据保存验证
		if (i != 1)
			throw new RuntimeException("保存阈值失败，请重试！");
	}

	/**
	 * @param id:
	 * @Description 根据id获取阈值详情
	 * @Date 2021/4/13 10:09
	 * @return: qrsoft.information.dto.output.ThresholdOutput
	 **/
	@Override
	public ThresholdOutput detail(Integer id) {
		Threshold threshold = thresholdMapper.selectById(id);
		if (threshold == null)
			throw new RuntimeException("阈值信息不存在或已被删除，请重试！");
		ThresholdOutput output = new ThresholdOutput();
		BeanUtils.copyProperties(threshold, output);
		return output;
	}
}
