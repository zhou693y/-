package qrsoft.common.entity;

import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 设备厂商表
 */
@Data
@TableName("device_factory")
public class DeviceFactory implements Serializable {
	/**
	* 
	*/
	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 设备名称
	 */
	@TableField("name")
	private String name;

	/**
	 * 电话
	 */
	@TableField("phone")
	private String phone;

	/**
	 * 联系人
	 */
	@TableField("person")
	private String person;

	/**
	 * 联系电话
	 */
	@TableField("person_tel")
	private String personTel;

	/**
	 * 地址
	 */
	@TableField("address")
	private String address;

	/**
	 * 备注
	 */
	@TableField("memo")
	private String memo;
	
	/**
	 * 删除状态
	 * <p>
	 * 0:正常，1:删除
	 */
	@TableField("del_flag")
	@TableLogic(value = "0", delval = "1")
	private Integer delFlag = 0;

}
