package qrsoft.information.service.impl;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import qrsoft.common.entity.Experience;
import qrsoft.common.util.SQLUtil;
import qrsoft.information.dto.input.ExperienceInput;
import qrsoft.information.dto.output.ExperienceOutPut;
import qrsoft.information.dto.page.ExperiencePage;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.mapper.ExperienceMapper;
import qrsoft.information.service.IExperienceService;

/**
 * @ClassName ExperienceServiceImpl
 * @Description 经验实现类
 * @Author HL
 * @Date 2021/4/6 16:22
 */
@Service
public class ExperienceServiceImpl implements IExperienceService {

	@Autowired
	private ExperienceMapper experienceMapper;

	/**
	 * 经验数据保存/修改
	 *
	 * @param input 经验数据
	 */
	@Override
	public void saveOrUpdate(ExperienceInput input) {
		// 根据名统计数量
		Integer count = experienceMapper.countByName(input.getTitle());
		// 获取对应的实体
		Experience experience = input.getId() == null ? new Experience() : experienceMapper.selectById(input.getId());
		// 修改时判断对应的数据是否存在
		if (input.getId() != null && experience == null)
			throw new RuntimeException("经验不存在或已删除");
		// 判断标题是否被占用
		if (input.getId() == null && count != 0)
			throw new RuntimeException("该标题已使用");
		if (input.getId() != null && !experience.getTitle().equals(input.getTitle()) && count != 0)
			throw new RuntimeException("该标题已使用");

		if (input.getId() == null) {
			experience.setCreateTime(new Date());
		}
		// 入参转实体类
		ExperienceInput.inputToEntity(experience, input);
		// 保存数据
		int i = input.getId() == null ? experienceMapper.insert(experience) : experienceMapper.updateById(experience);
		// 验证保存是否成功
		if (i != 1)
			throw new RuntimeException("经验数据保存失败");

	}

	/**
	 * 删除经验
	 *
	 * @param id 经验id
	 */
	@Override
	public void delete(Integer id) {
		int i = experienceMapper.deleteById(id);
		if (i != 1)
			throw new RuntimeException("删除失败");

	}

	/**
	 * 经验信息分页查询
	 *
	 * @param input 查询参数
	 * @return ResultPage<ExperienceOutPut>
	 */
	@Override
	public ResultPage<ExperienceOutPut> pageByParam(ExperiencePage input) {
		QueryWrapper<Experience> query = new QueryWrapper<>();
		// 查询条件-标题
		if (StringUtils.isNotBlank(input.getTitle()))
			query.like("title", SQLUtil.filter(input.getTitle()));
		// 倒序
		query.orderByDesc("id");

		// 分页条件
		Page<Experience> page = new Page<>(input.getPage(), input.getLimit());
		// 查询结果
		Page<Experience> experiencePage = experienceMapper.selectPage(page, query);
		// 数据转换及返回值封装
		ResultPage<ExperienceOutPut> outputs = new ResultPage<>(experiencePage);
		List<ExperienceOutPut> list = experiencePage.getRecords().stream().map(ExperienceOutPut::entityToOutput)
				.collect(Collectors.toList());
		outputs.setList(list);
		return outputs;
	}

	/**
	 * 获取经验详情
	 *
	 * @param id 经验id
	 * @return ExperienceOutPut
	 */
	@Override
	public ExperienceOutPut detail(Integer id) {
		Experience experience = experienceMapper.selectById(id);
		if (experience == null)
			throw new RuntimeException("经验不存在或已删除");
		return ExperienceOutPut.entityToOutput(experience);
	}

}
