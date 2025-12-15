package qrsoft.information.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import qrsoft.common.entity.StationSolarPrice;

import java.util.Date;

@Repository
public interface StationSolarPriceMapper extends BaseMapper<StationSolarPrice> {

	/**
	 * 根据电站和实施日期统计电站电价数量
	 *
	 * @param station   电站id
	 * @param beginDate 实施日期
	 * @return 电站电价数量
	 */
	@Select("select count(1) from station_solar_price where station = #{station} and begin_date = #{beginDate}")
	Integer countByStationAndBeginDate(Integer station, Date beginDate);
}
