package qrsoft.information.service;

import qrsoft.information.dto.input.StationPhotoInput;
import qrsoft.information.dto.vo.ResultPage;
import qrsoft.information.dto.input.StationInput;
import qrsoft.information.dto.output.StationOutput;
import qrsoft.information.dto.output.StationSimpleOutput;
import qrsoft.information.dto.page.StationPage;

public interface IStationService {

	/**
	 * 电站数据保存/修改
	 *
	 * @param input 电站数据
	 */
	void saveOrUpdate(StationInput input);

	/**
	 * 电站图片修改
	 *
	 * @param input 电站图片参数
	 */
	void savePhoto(StationPhotoInput input);

	/**
	 * 电站数据分页查询
	 *
	 * @param input 分页查询参数
	 * @return 分页查询结果
	 */
	ResultPage<StationSimpleOutput> pageByParam(StationPage input);

	/**
	 * 电站信息详情
	 *
	 * @param id 电站id
	 * @return 电站详情信息
	 */
	StationOutput detail(Integer id);

	/**
	 * 电站信息删除
	 *
	 * @param id 电站id
	 */
	void delete(Integer id);
}
