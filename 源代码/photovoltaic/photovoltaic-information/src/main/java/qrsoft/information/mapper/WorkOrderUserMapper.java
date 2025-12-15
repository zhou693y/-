package qrsoft.information.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.springframework.stereotype.Repository;
import qrsoft.common.entity.WorkOrder;
import qrsoft.common.entity.WorkOrderUser;

@Repository
public interface WorkOrderUserMapper extends BaseMapper<WorkOrderUser> {

}
