package qrsoft.information.service;

import qrsoft.information.dto.input.InspectionPointInput;
import qrsoft.information.dto.output.InspectionItemOutput;
import qrsoft.information.dto.output.InspectionPointDetailOutput;
import qrsoft.information.dto.output.InspectionPointOutput;
import qrsoft.information.dto.page.InspectionPointPage;
import qrsoft.information.dto.vo.ResultPage;

import java.util.List;

/**
 * @ClassName InspectionPointService
 * @Description
 * @Author zh
 * @Date 2021/4/8 17:02
 */

public interface InspectionPointService {

    /**
     * 分页查询巡检点
     * @param input
     * @return
     */
    ResultPage<InspectionPointOutput> pagePointByParam(InspectionPointPage input);

    /**
     * 获取巡检点列表
     * @return
     */
    List<InspectionPointOutput> getPointList();
    /**
     * 查询明细巡检点
     * @param id
     * @return
     */
    InspectionPointInput detailPoint(Integer id);

    /**
     * 查看巡检点
     * @param id
     * @return
     */
    InspectionPointDetailOutput viewPoint(Integer id);

    /**
     * 保存巡检点
     * @param input
     */
    void saveOrUpdatePoint(InspectionPointInput input);

    /**
     * 删除巡检点
     * @param id
     */
    void deletePoint(Integer id);

    /**
     * 根据巡检点获取事项
     * @param pointId
     */
    List<InspectionItemOutput> getItemByPoint(Integer pointId);
}
