package qrsoft.information.service;

import qrsoft.information.dto.input.ExperienceInput;
import qrsoft.information.dto.output.ExperienceOutPut;
import qrsoft.information.dto.page.ExperiencePage;
import qrsoft.information.dto.vo.ResultPage;

/**
 * @ClassName IExperienceService
 * @Description 经验接口类
 * @Author HL
 * @Date 2021/4/6 16:22
 */
public interface IExperienceService {

	/**
	 * 经验数据保存/修改
	 *
	 * @param input 经验数据
	 */
	void saveOrUpdate(ExperienceInput input);

	/**
	 * 删除经验
	 *
	 * @param id 经验id
	 */
	void delete(Integer id);

	/**
	 * 经验信息分页查询
	 *
	 * @param input 查询参数
	 * @return ResultPage<ExperienceOutPut>
	 */
	ResultPage<ExperienceOutPut> pageByParam(ExperiencePage page);

	/**
	 * 获取经验详情
	 *
	 * @param id 经验id
	 * @return ExperienceOutPut
	 */
	ExperienceOutPut detail(Integer id);
}
