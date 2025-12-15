package qrsoft.information.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import qrsoft.common.entity.DeviceFactory;

@Repository
public interface DeviceFactoryMapper extends BaseMapper<DeviceFactory> {

	/**
	 * 根据设备厂商名统计数量
	 *
	 * @param name 设备厂商名称
	 * @return 设备厂商数量
	 */
	@Select("select count(1) from device_factory where name = #{name} and del_flag = 0")
	Integer countByName(String name);

	/**
	 * 根据设备厂商id获取设备厂商信息
	 *
	 * @param id 设备厂商id
	 * @return 设备厂商信息
	 */
	@Select("select * from device_factory where id = #{id}")
	DeviceFactory getDeviceFactoryById(Integer id);

}
