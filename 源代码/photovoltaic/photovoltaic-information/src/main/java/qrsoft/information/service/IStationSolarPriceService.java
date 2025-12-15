package qrsoft.information.service;

import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.StationSolarPriceInput;
import qrsoft.information.dto.output.StationSolarPriceOutput;
import qrsoft.information.dto.page.StationSolarPricePage;

public interface IStationSolarPriceService {

	/**
	 * 电站电价保存/修改
	 *
	 * @param input 电站电价信息
	 */
	void saveOrUpdate(StationSolarPriceInput input);

	/**
	 * 电站电价分页查询
	 *
	 * @param input 电站电价分页查询条件
	 * @return 电站电价分页查询结果
	 */
	ResultPage<StationSolarPriceOutput> pageByParam(StationSolarPricePage input);

	/**
	 * 电站电价详情
	 *
	 * @param id 电站电价id
	 * @return 电站电价详情
	 */
	StationSolarPriceOutput detail(Integer id);

	/**
	 * 电站电价删除
	 *
	 * @param id 电站电价id
	 */
	void delete(Integer id);
}
