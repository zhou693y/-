package qrsoft.information.mapper;

import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import qrsoft.common.entity.Device;

@Repository
public interface DeviceMapper extends BaseMapper<Device> {

	/**
	 * 根据设备名统计数量
	 *
	 * @param name 设备名称
	 * @return 设备数量
	 */
	@Select("select count(1) from device where name = #{name}")
	Integer countByName(String name);

	/**
	 * 根据设备id获取设备信息
	 *
	 * @param id 设备id
	 * @return 设备信息
	 */
	@Select("select * from device where id = #{id}")
	Device getDeviceById(Integer id);

	/**
	 * 根据设备类型获取设备信息
	 *
	 * @param type 设备类型
	 * @return 设备信息
	 */
	@Select("select * from device where type = #{type}")
	Device getDeviceByType(Integer type);

}
