package qrsoft.information.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import qrsoft.common.entity.Weather;

@Repository
public interface WeatherMapper extends BaseMapper<Weather> {

	/**
	 * 获取最近一条天气信息
	 *
	 * @return 最近一条天气信息
	 */
	@Select("select * from weather order by weather_time desc limit 1")
	Weather queryLastWeather();
}
