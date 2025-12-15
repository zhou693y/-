package qrsoft.information.service;

import qrsoft.information.dto.input.HandleOrderInput;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.WorkOrderInput;
import qrsoft.information.dto.output.WorkOrderOutput;
import qrsoft.information.dto.page.WorkOrderPage;

public interface IWorkOrderService {

    /**
     * 故障工单分页查询
     *
     * @param input 查询参数
     * @return ResultPage<WorkOrderOutput>
     */
    ResultPage<WorkOrderOutput> pageByParam(WorkOrderPage input);

    /**
     * 获取故障工单详情
     *
     * @param id 故障工单id
     * @return WorkOrderOutput
     */
    WorkOrderOutput detail(Integer id);

    /**
     * 故障工单保存/修改
     *
     * @param input 故障工单数据
     */
    void saveOrUpdate(WorkOrderInput input);

    /**
     * 删除故障工单
     *
     * @param id 故障工单id
     */
    void delete(Integer id);

    /**
     * 处理故障工单
     *
     * @param id 故障工单id
     */
    void handleOrder(HandleOrderInput input);

}
