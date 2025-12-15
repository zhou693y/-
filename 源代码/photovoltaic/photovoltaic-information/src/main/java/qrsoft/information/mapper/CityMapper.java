package qrsoft.information.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import qrsoft.common.entity.City;

import java.util.List;

@Repository
public interface CityMapper extends BaseMapper<City> {

	/**
	 * 根据省id获取省包含啊的市
	 *
	 * @param province 省id
	 * @return 市列表
	 */
	@Select("select c.* from city c left join province p on c.province_code = p.province_code where p.id = #{province}")
	List<City> cityList(Integer province);
}
