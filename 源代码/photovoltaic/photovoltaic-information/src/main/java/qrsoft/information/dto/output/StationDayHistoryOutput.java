package qrsoft.information.dto.output;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName StationDayHistoryOutput
 * @Description
 * @Author zh
 * @Date 2021/4/13 11:15
 */
@Data
public class StationDayHistoryOutput {

    /**
     * 主键id
     */
    @ApiModelProperty(value = "主键id")
    private Integer id;

    /**
     * 时间
     */
    @ApiModelProperty(value = "时间")
    private Date date;

    /**
     * 实际发电量
     */
    @ApiModelProperty(value = "实际发电量")
    private Double kWh;

    @ApiModelProperty(value = "损失发电量")
    private Double lossKWh;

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

}
