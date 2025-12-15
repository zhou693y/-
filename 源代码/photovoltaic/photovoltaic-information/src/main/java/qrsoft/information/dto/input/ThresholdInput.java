package qrsoft.information.dto.input;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

/**
 * @ClassName WorkOrderInput
 * @Description 阈值
 * @Author zh
 * @Date 2021/4/6 18:00
 */

@Data
public class ThresholdInput {

    @ApiModelProperty(value = "主键id", example = "0")
    private Integer id;

    /**
     * 分类（0：电站  1：汇流箱  2：逆变器  3：直流柜）
     */
    @ApiModelProperty(value = "分类（0：电站  1：汇流箱  2：逆变器  3：直流柜）", required = true, example = "0")
    @NotNull(message = "报警分类不能为空")
    private Integer classification;

    /**
     * 类型（0：效能比  1：发电量）
     */
    @ApiModelProperty(value = "类型（0：效能比  1：发电量 2:（汇流箱）电流/功率 3：效率 4:（直流柜）电流/功率）", required = true, example = "0")
    @NotNull(message = "报警类型不能为空")
    private Integer type;

    /**
     * 级别（0：低  1：中  2：高）
     */
    @ApiModelProperty(value = "级别（0：低  1：中  2：高）", required = true, example = "0")
    @NotNull(message = "报警级别不能为空")
    private Integer level;

    /**
     * 周期（0：10分钟  1：30分钟  2：45分钟  3：1小时）
     */
    @ApiModelProperty(value = "周期（0：10分钟  1：30分钟  2：45分钟  3：1小时）", required = true, example = "0")
    @NotNull(message = "判断周期不能为空")
    private Integer cycle;

    /**
     * 周期开始时间
     */
    @ApiModelProperty(value = "周期开始时间(0-23)", required = true, example = "0")
    @NotNull(message = "执行周期不能为空")
    private Integer startTime;

    /**
     * 周期结束时间
     */
    @ApiModelProperty(value = "周期结束时间(0-23)", required = true, example = "0")
    @NotNull(message = "执行周期不能为空")
    private Integer endTime;

    /**
     * 是否启用（0：启用  1：禁用）
     */
    @ApiModelProperty(value = "是否启用（0：启用  1：禁用）", example = "0")
    private Integer isEnable;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注", example = "0")
    private String memo;
}
