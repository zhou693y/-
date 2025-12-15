package qrsoft.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @ClassName StationDay
 * @Description
 * @Author zh
 * @Date 2021/4/13 13:53
 */

@Data
@TableName("station_day")
public class StationDay implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 电站id
     */
    @TableField("station")
    private Integer station;

    /**
     * 时间
     */
    @TableField("date")
    private Date date;

    /**
     * 实际发电量
     */
    @TableField("kwh")
    private Double kwh;

    /**
     * 预测发电量
     */
    @TableField("forecast_pg")
    private Double forecastPg;

    /**
     * 模拟发电量
     */
    @TableField("simulation_pg")
    private Double simulationPg;

    /**
     * 辐照发电量
     */
    @TableField("radiation_pg")
    private Double radiationPg;

    /**
     * 辐照值
     */
    @TableField("radiation")
    private Double radiation;

    /**
     * 最高太阳能辐照度
     */
    @TableField("max_radiation")
    private Double maxRadiation;

    /**
     * 平均辐照值
     */
    @TableField("avg_radiation")
    private Double avgRadiation;

    /**
     * 累计辐照值
     */
    @TableField("total_radiation")
    private Double totalRadiation;


    /**
     * 功率
     */
    @TableField("power")
    private Double power;

    /**
     * 效能比
     */
    @TableField("ratio")
    private Double ratio;

    /**
     * 辐照效能比
     */
    @TableField("rad_ration")
    private Double radRation;

    /**
     * 总发电量
     */
    @TableField("total_kwh")
    private Double totalKwh;

    /**
     * 最大功率
     */
    @TableField("max_power")
    private Double maxPower;

    /**
     * 平均功率
     */
    @TableField("avg_power")
    private Double avgPower;

    /**
     * 发电小时数
     */
    @TableField("hours")
    private Double hours;

    /**
     * 反向有功电度
     */
    @TableField("uses")
    private Double uses;

    /**
     * 总反向有功电度
     */
    @TableField("total_use")
    private Double totalUse;

    /**
     * 正向有功电度尖
     */
    @TableField("sharp")
    private Double sharp;

    /**
     * 正向有功电度峰
     */
    @TableField("peak")
    private Double peak;

    /**
     * 正向有功电度谷
     */
    @TableField("valley")
    private Double valley;

    /**
     * 正向有功电度平
     */
    @TableField("flat")
    private Double flat;

    /**
     * 当日收入
     */
    @TableField("income")
    private Double income;

    /**
     * 总收入
     */
    @TableField("total_income")
    private Double totalIncome;

    /**
     * 备注
     */
    @TableField("memo")
    private String memo;

    /**
     * 修改标识(默认是：0.编辑为1)
     */
    @TableField("flag")
    private Integer flag;
}
