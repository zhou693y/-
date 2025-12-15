package qrsoft.information.dto.page;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class LossKWhPage {

	@ApiModelProperty(value = "损失分类(0：自然损耗，1：故障停电)", example = "0")
	private Integer faultType;

	@ApiModelProperty(value = "损失类型(1：逆变器  2：电表  3：停电  4：计划  5：其他)", example = "0")
	private Integer lossType;

	@ApiModelProperty("开始日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date start;

	@ApiModelProperty("结束日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date end;

	@ApiModelProperty("描述")
	private String lossDescription;

	@ApiModelProperty(value = "分页查询page", example = "1")
	private Integer page = 1;

	@ApiModelProperty(value = "分页查询limit", example = "10")
	private Integer limit = 10;
}
