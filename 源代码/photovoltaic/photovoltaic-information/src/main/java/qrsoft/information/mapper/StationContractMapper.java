package qrsoft.information.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import qrsoft.common.entity.StationContract;

import java.util.Date;
import java.util.List;

@Repository
public interface StationContractMapper extends BaseMapper<StationContract> {

	/**
	 * 根据合同编号统计数量
	 *
	 * @param no 合同编号
	 * @return 合同数量
	 */
	@Select("select count(1) from station_contract where no = #{no}")
	Integer countByNo(String no);

	/**
	 * 获取某电站在某段时间的最后一份合同
	 *
	 * @param station 电站id
	 * @param begin   开始时间
	 * @param end     结束时间
	 * @return 电站信息
	 */
	@Select("select * from station_contract where station = #{station} and begin_date <= #{end} and end_date >= #{begin}")
	List<StationContract> getYearByStation(Integer station, Date begin, Date end);
}
