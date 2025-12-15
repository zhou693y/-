package qrsoft.information.service;

import qrsoft.information.dto.output.InspectionItemDetailOutput;
import qrsoft.information.dto.output.InspectionManageOutput;
import qrsoft.information.dto.output.InspectionProjectOutput;

import java.util.List;
import java.util.Map;

/**
 * @ClassName InspectionService
 * @Description
 * @Author zh
 * @Date 2021/4/8 17:02
 */

public interface InspectionService {

    /**
     * 获取巡检项目列表
     * @return
     */
    List<InspectionProjectOutput> getProjectList();

    /**
     * 根据巡检项目获取巡检内容及事项
     * @param projectId
     * @return
     */
    List<InspectionItemDetailOutput> getItemListByProject(Integer projectId);

    /**
     * 获取巡检进度列表
     *
     * @return
     */
    Map<String, List<InspectionManageOutput>> getManageList();

}
