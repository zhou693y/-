package qrsoft.information.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import qrsoft.common.entity.Station;

@Repository
public interface StationMapper extends BaseMapper<Station> {

	/**
	 * 根据电站名称统计电站数量
	 *
	 * @param name 电站名称
	 * @return 电站数量
	 */
	@Select("select count(1) from station where name = #{name} and del_flag = 0")
	Integer countByName(String name);

	/**
	 * 根据电站id获取电站简略信息
	 *
	 * @param id 电站id
	 * @return 电站简略信息
	 */
	@Select("select id,name,short_name,type,status,own,install_capacity,maintain_person from station where id = #{id}")
	Station getSimpleById(Integer id);
}
