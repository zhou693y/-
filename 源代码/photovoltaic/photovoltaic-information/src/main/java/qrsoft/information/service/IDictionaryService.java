package qrsoft.information.service;

import qrsoft.information.dto.output.AreaOutput;
import qrsoft.information.dto.output.CityOutput;
import qrsoft.information.dto.output.ProvinceOutput;

import java.util.List;

public interface IDictionaryService {

	/**
	 * 获取省列表
	 *
	 * @return 省列表数据
	 */
	List<ProvinceOutput> provinceList();

	/**
	 * 根据省id获取市列表
	 *
	 * @param province 省id
	 * @return 市列表
	 */
	List<CityOutput> cityList(Integer province);

	/**
	 * 根据市id获取区县列表
	 *
	 * @param city 市id
	 * @return 区县列表
	 */
	List<AreaOutput> areaList(Integer city);
}
