package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 电站信息表
 */
@Data
@TableName("station")
public class Station implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 主键id
	 */
	@TableId(value = "id", type = IdType.AUTO)
	private Integer id;

	/**
	 * 电站编号
	 */
	@TableField("no")
	private String no;

	/**
	 * 电站名称
	 */
	@TableField("name")
	private String name;

	/**
	 * 电站简称
	 */
	@TableField("short_name")
	private String shortName;

	/**
	 * 装机容量
	 */
	@TableField("install_capacity")
	private Double installCapacity;

	/**
	 * 电站状态
	 * <p>
	 * 0：运行中  1：建设中  2：未开工  3：维修中
	 */
	@TableField("status")
	private Integer status;

	/**
	 * 电站类型
	 * <p>
	 * 0：分布式电站  1：地面式电站  2：大棚电站
	 */
	@TableField("type")
	private Integer type;

	/**
	 * 电站经度
	 */
	@TableField("lon")
	private Double lon;

	/**
	 * 电站纬度
	 */
	@TableField("lat")
	private Double lat;

	/**
	 * 运维负责人
	 * <p>
	 * 关联SysUser
	 */
	@TableField("maintain_person")
	private Integer maintainPerson;

	/**
	 * 电站负责人
	 * <p>
	 * 关联SysUser
	 */
	@TableField("station_person")
	private Integer stationPerson;

	/**
	 * 电站施工负责人
	 */
	@TableField("construction_person")
	private String constructionPerson;

	/**
	 * 电站设计负责人
	 */
	@TableField("design_person")
	private String designPerson;

	/**
	 * 电站所属业主
	 */
	@TableField("own")
	private String own;

	/**
	 * 省
	 * <p>
	 * 关联Province
	 */
	@TableField("province_id")
	private Integer provinceId;

	/**
	 * 市
	 * <p>
	 * 关联City
	 */
	@TableField("city_id")
	private Integer cityId;

	/**
	 * 区县
	 * <p>
	 * 关联Area
	 */
	@TableField("area_id")
	private Integer areaId;

	/**
	 * 具体地址
	 */
	@TableField("address")
	private String address;

	/**
	 * 售电方式
	 * <p>
	 * 0：全额上网  1：自发自用  2：余电上网
	 */
	@TableField("sale_type")
	private Integer saleType;

	/**
	 * 年度合同发电量
	 */
	@TableField("contract_power")
	private Double contractPower;

	/**
	 * 电站合同时间
	 */
	@TableField("contract_time")
	private Date contractTime;

	/**
	 * 协议效能比
	 */
	@TableField("protocol_pr")
	private Double protocolPr;

	/**
	 * 并网时间
	 */
	@TableField("net_time")
	private Date netTime;

	/**
	 * 预计年均辐照值
	 */
	@TableField("avg_radio")
	private Double avgRadio;

	/**
	 * 模拟系统效率
	 */
	@TableField("efficiency")
	private Double efficiency;

	/**
	 * 电站基本概况
	 */
	@TableField("station_desc")
	private String stationDesc;

	/**
	 * 组件信息
	 */
	@TableField("component_info")
	private String componentInfo;

	/**
	 * 建设周期
	 */
	@TableField("build_cycle")
	private Integer buildCycle;

	/**
	 * 并网接入等级
	 */
	@TableField("join_level")
	private Integer joinLevel;

	/**
	 * 电站图片
	 */
	@TableField("photo_path")
	private String photoPath;

	/**
	 * 总输入发电量
	 */
	@TableField("total_in_power")
	private Double totalInPower;

	/**
	 * 平均效率
	 */
	@TableField("average_efficiency")
	private Double averageEfficiency;

	/**
	 * 总输出发电量
	 */
	@TableField("total_out_power")
	private Double totalOutPower;

	/**
	 * 删除状态
	 * <p>
	 * 0:正常，1:删除
	 */
	@TableField("del_flag")
	@TableLogic(value = "0", delval = "1")
	private Integer delFlag = 0;
}
