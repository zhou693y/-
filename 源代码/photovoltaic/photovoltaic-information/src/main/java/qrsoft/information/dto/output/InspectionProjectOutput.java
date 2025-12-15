package qrsoft.information.dto.output;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @ClassName InspectionProjectOutput
 * @Description
 * @Author zh
 * @Date 2021/4/13 17:25
 */
@Data
public class InspectionProjectOutput {

    /**
     * 主键id
     */
    @ApiModelProperty(value = "主键id")
    private Integer id;

    /**
     * 巡检项目名称
     */
    @ApiModelProperty(value = "巡检项目名称")
    private String name;

    /**
     * 设备类型(外键)
     */
    @ApiModelProperty(value = "设备类型")
    private Integer deviceType;

    /**
     * 所属电站id
     */
    @ApiModelProperty(value = "所属电站id")
    private Integer station;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String memo;

}
