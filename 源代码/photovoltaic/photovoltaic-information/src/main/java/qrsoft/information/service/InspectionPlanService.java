package qrsoft.information.service;

import qrsoft.information.dto.input.InspectionPlanInput;
import qrsoft.information.dto.output.InspectionPlanDetailOutput;
import qrsoft.information.dto.output.InspectionPlanOutput;
import qrsoft.information.dto.page.InspectionPlanPage;
import qrsoft.information.dto.vo.ResultPage;

/**
 * @ClassName InspectionPlanService
 * @Description
 * @Author zh
 * @Date 2021/4/8 17:02
 */

public interface InspectionPlanService {

    /**
     * 分页查询巡检计划
     * @param input
     * @return
     */
    ResultPage<InspectionPlanOutput> pagePlanByParam(InspectionPlanPage input);

    /**
     * 查询明细巡检计划
     * @param id
     * @return
     */
    InspectionPlanInput detailPlan(Integer id);

    /**
     * 查看巡检计划
     * @param id
     * @return
     */
    InspectionPlanDetailOutput viewPlan(Integer id);

    /**
     * 保存巡检计划
     * @param input
     */
    void saveOrUpdatePlan(InspectionPlanInput input);

    /**
     * 删除巡检计划
     * @param id
     */
    void deletePlan(Integer id);
}
