package qrsoft.information.dto.output;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @ClassName StationDailyPowerOutput
 * @Description
 * @Author zh
 * @Date 2021/4/27 10:50
 */

@Data
public class StationDailyPowerOutput {


	/**
	 * 电站id
	 */
	@ApiModelProperty("电站id")
	private Integer station;

	/**
	 * 电站发电日期
	 * <p>
	 * yyyy-MM-dd
	 */
	@ApiModelProperty("电站发电日期")
	private String powerDate;

	/**
	 * 日输入电量
	 */
	@ApiModelProperty("日输入电量")
	private Double inPower;

	/**
	 * 日输出电量
	 */
	@ApiModelProperty("日输出电量")
	private Double outPower;

	/**
	 * 日发电效率
	 */
	@ApiModelProperty("日发电效率")
	private Double powerRatio;
	/**
	 * 损失发电量
	 */
	@ApiModelProperty("损失发电量")
	private Double lossKwh;
}
