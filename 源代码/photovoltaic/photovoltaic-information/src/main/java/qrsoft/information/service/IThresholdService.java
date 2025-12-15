package qrsoft.information.service;


import qrsoft.information.dto.input.ThresholdInput;
import qrsoft.information.dto.output.ThresholdOutput;
import qrsoft.information.dto.page.ThresholdPage;
import qrsoft.information.dto.vo.ResultPage;

public interface IThresholdService {

    /**
     * 阈值分页查询
     *
     * @param input 分页查询参数
     * @return 分页查询结果
     */
    ResultPage<ThresholdOutput> pageByParam(ThresholdPage input);

    /**
     * 阈值数据保存/修改
     *
     * @param input 阈值数据
     */
    void saveOrUpdate(ThresholdInput input);

    /**
     * 阈值信息详情
     *
     * @param id 阈值id
     * @return 阈值详情信息
     */
    ThresholdOutput detail(Integer id);
}
