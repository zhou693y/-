package qrsoft.information.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import qrsoft.common.entity.Area;
import qrsoft.common.entity.City;
import qrsoft.common.entity.Province;
import qrsoft.information.dto.output.AreaOutput;
import qrsoft.information.dto.output.CityOutput;
import qrsoft.information.dto.output.ProvinceOutput;
import qrsoft.information.mapper.AreaMapper;
import qrsoft.information.mapper.CityMapper;
import qrsoft.information.mapper.ProvinceMapper;
import qrsoft.information.service.IDictionaryService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DictionaryServiceImpl implements IDictionaryService {

	@Autowired
	private ProvinceMapper provinceMapper;

	@Autowired
	private CityMapper cityMapper;

	@Autowired
	private AreaMapper areaMapper;

	/**
	 * 获取省列表
	 *
	 * @return 省列表数据
	 */
	@Override
	public List<ProvinceOutput> provinceList() {
		List<Province> provinces = provinceMapper.selectList(null);
		return provinces.stream().map(ProvinceOutput::entityToOutput).collect(Collectors.toList());
	}

	/**
	 * 根据省id获取市列表
	 *
	 * @param province 省id
	 * @return 市列表
	 */
	@Override
	public List<CityOutput> cityList(Integer province) {
		List<City> cities = cityMapper.cityList(province);
		return cities.stream().map(CityOutput::entityToOutput).collect(Collectors.toList());
	}

	/**
	 * 根据市id获取区县列表
	 *
	 * @param city 市id
	 * @return 区县列表
	 */
	@Override
	public List<AreaOutput> areaList(Integer city) {
		List<Area> areas = areaMapper.areaList(city);
		return areas.stream().map(AreaOutput::entityToOutput).collect(Collectors.toList());
	}
}
