package qrsoft.information.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import qrsoft.common.entity.KWhAmmeter;

@Repository
public interface KWhAmmeterMapper extends BaseMapper<KWhAmmeter> {
}
