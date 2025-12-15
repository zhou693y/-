package qrsoft.information.dto.output;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @ClassName InspectionManageOutput
 * @Description
 * @Author zh
 * @Date 2021/4/13 13:06
 */
@Data
public class InspectionManageOutput {
    /**
     * 主键id
     */
    @ApiModelProperty("主键id")
    private Integer id;

    /**
     * 所属电站id
     */
    @ApiModelProperty("所属电站id")
    private Integer station;

    /**
     * 巡检计划id
     */
    @ApiModelProperty("巡检计划id")
    private Integer plan;

    /**
     * 巡检管理名称
     */
    @ApiModelProperty("巡检管理名称")
    private String name;

    /**
     * 巡检开始日期
     */
    @ApiModelProperty("巡检开始日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date beginDate;

    /**
     * 巡检结束日期
     */
    @ApiModelProperty("巡检结束日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date endDate;

    /**
     * 巡检状态(0未巡检，1巡检中，2已巡检3、未完成)
     */
    @ApiModelProperty("巡检状态(0未巡检，1巡检中，2已巡检3、未完成)")
    private Integer status;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date createTime;
}
