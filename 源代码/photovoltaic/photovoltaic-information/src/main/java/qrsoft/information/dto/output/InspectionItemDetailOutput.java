package qrsoft.information.dto.output;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @ClassName InspectionItemDetailOutput
 * @Description
 * @Author zh
 * @Date 2021/4/9 10:31
 */
@Data
public class InspectionItemDetailOutput {

    /**
     * 主键id
     */
    @ApiModelProperty(value = "主键id")
    private Integer id;

    /**
     * 所属电站id
     */
    @ApiModelProperty(value = "所属电站id")
    private Integer station;

    /**
     * 巡检内容Id
     */
    @ApiModelProperty(value = "巡检内容Id")
    private Integer contentId;

    /**
     * 巡检项目id
     */
    @ApiModelProperty(value = "巡检项目id")
    private Integer project;

    /**
     * 备注
     */
    @ApiModelProperty(value = "巡检事项")
    private String memo;
}
