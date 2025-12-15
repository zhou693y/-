package qrsoft.information.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import qrsoft.common.entity.Area;

import java.util.List;

@Repository
public interface AreaMapper extends BaseMapper<Area> {

	/**
	 * 根据市id获取市包含的区县
	 *
	 * @param city 市id
	 * @return 区县列表
	 */
	@Select("select a.* from area a left join city c on a.city_code = c.city_code where c.id = #{city}")
	List<Area> areaList(Integer city);
}
