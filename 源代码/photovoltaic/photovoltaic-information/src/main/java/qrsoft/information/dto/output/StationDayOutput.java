package qrsoft.information.dto.output;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.Locale;

/**
 * @ClassName StationDayOutput
 * @Description
 * @Author zh
 * @Date 2021/4/13 14:00
 */
@Data
public class StationDayOutput {

    /**
     * 主键id
     */
    @ApiModelProperty(value = "主键id")
    private Integer id;

    /**
     * 时间
     */
    @ApiModelProperty(value = "时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date date;

    /**
     * 实际发电量
     */
    @ApiModelProperty(value = "实际发电量")
    private Double kwh;

    @ApiModelProperty(value = "损失发电量")
    private Double lossKwh;

    /**
     * 预测发电量
     */
    @ApiModelProperty(value = "预测发电量")
    private Double forecastPg;

    /**
     * 模拟发电量
     */
    @ApiModelProperty(value = "模拟发电量")
    private Double simulationPg;

    /**
     * 辐照发电量
     */
    @ApiModelProperty(value = "辐照发电量")
    private Double radiationPg;

    /**
     * 辐照值
     */
    @ApiModelProperty(value = "辐照值")
    private Double radiation;

    /**
     * 最高太阳能辐照度
     */
    @ApiModelProperty(value = "最高太阳能辐照度")
    private Double maxRadiation;

    /**
     * 累计辐照值
     */
    @ApiModelProperty(value = "累计辐照值")
    private Double totalRadiation;

    /**
     * 平均辐照值
     */
    @ApiModelProperty(value = "平均辐照值")
    private Double avgRadiation;

    /**
     * 功率
     */
    @ApiModelProperty(value = "功率")
    private Double power;

    /**
     * 效能比
     */
    @ApiModelProperty(value = "效能比")
    private Double ratio;

    /**
     * 辐照效能比
     */
    @ApiModelProperty(value = "辐照效能比")
    private Double radRation;

    /**
     * 总发电量
     */
    @ApiModelProperty(value = "总发电量")
    private Double totalKwh;

    /**
     * 最大功率
     */
    @ApiModelProperty(value = "最大功率")
    private Double maxPower;

    /**
     * 平均功率
     */
    @ApiModelProperty(value = "平均功率")
    private Double avgPower;

    /**
     * 发电小时数
     */
    @ApiModelProperty(value = "发电小时数")
    private Double hours;

    /**
     * 反向有功电度
     */
    @ApiModelProperty(value = "反向有功电度")
    private Double uses;

    /**
     * 总反向有功电度
     */
    @ApiModelProperty(value = "总反向有功电度")
    private Double totalUse;

    /**
     * 正向有功电度尖
     */
    @ApiModelProperty(value = "正向有功电度尖")
    private Double sharp;

    /**
     * 正向有功电度峰
     */
    @ApiModelProperty(value = "正向有功电度峰")
    private Double peak;

    /**
     * 正向有功电度谷
     */
    @ApiModelProperty(value = "正向有功电度谷")
    private Double valley;

    /**
     * 正向有功电度平
     */
    @ApiModelProperty(value = "正向有功电度平")
    private Double flat;

    /**
     * 当日收入
     */
    @ApiModelProperty(value = "当日收入")
    private Double income;

    /**
     * 总收入
     */
    @ApiModelProperty(value = "总收入")
    private Double totalIncome;
}
