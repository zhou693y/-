package qrsoft.information.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import qrsoft.common.entity.KWhStation;

import java.util.List;
import java.util.Map;

@Repository
public interface KWhStationMapper extends BaseMapper<KWhStation> {
    /**
     * @Description: 获取年（除今天）发电量
     * @Author: Young
     * @Date: 2021/4/25 16:48
     * @param: [yearFirstDate, currentDate]
     * @return:
     **/
    @Select("select IFNULL(sum(kwh),0) as total from k_wh_station where power_date between #{yearFirstDate} and #{currentDate};")
    Double yearPower(String yearFirstDate, String currentDate);

    @Select("select DATE_FORMAT(power_date, '%Y-%m') as month, sum(kwh) as kwh from k_wh_station where station= #{id} AND DATE_FORMAT" +
                    "(power_date, '%Y-%m')  >= #{startMonth} group by month order by month")
    List<Map<String, Object>> kWhStatisticByMonth(Integer id, String startMonth);
}
