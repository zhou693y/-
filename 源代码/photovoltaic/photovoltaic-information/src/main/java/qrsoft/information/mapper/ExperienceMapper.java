package qrsoft.information.mapper;

import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import qrsoft.common.entity.Device;
import qrsoft.common.entity.Experience;

@Repository
public interface ExperienceMapper extends BaseMapper<Experience> {

	/**
	 * 根据经验名统计数量
	 *
	 * @param title 经验名称
	 * @return 经验数量
	 */
	@Select("select count(1) from experience where title = #{title}")
	Integer countByName(String title);

	/**
	 * 根据经验id获取经验信息
	 *
	 * @param id 经验id
	 * @return 经验信息
	 */
	@Select("select * from experience where id = #{id}")
	Experience getExperienceById(Integer id);

}
