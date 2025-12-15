package qrsoft.information.dto.input;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.StationContract;

import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
public class StationContractInput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty(value = "所属电站ID", example = "0", required = true)
	@NotNull(message = "电站id不能为空")
	private Integer station;

	@ApiModelProperty("合同编号")
	private String no;

	@ApiModelProperty(value = "合同开始日期", required = true)
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@NotNull(message = "合同开始日期不能为空")
	private Date beginDate;

	@ApiModelProperty(value = "合同结束日期", required = true)
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@NotNull(message = "合同结束日期不能为空")
	private Date endDate;

	@ApiModelProperty(value = "合同发电量", required = true)
	@NotNull(message = "合同发电量不能为空")
	private Double contractPower;

	@ApiModelProperty(value = "协议效能比", required = true)
	@NotNull(message = "协议效能比不能为空")
	private Double protocolPr;

	@ApiModelProperty(value = "预计年均辐照值", required = true)
	@NotNull(message = "预计年均辐照值不能为空")
	private Double avgRadio;

	@ApiModelProperty(value = "模拟系统效率", required = true)
	@NotNull(message = "模拟系统效率不能为空")
	private Double efficiency;

	@ApiModelProperty("备注")
	private String memo;

	/**
	 * 电站合同入参转电站合同实体类
	 *
	 * @param contract 电站合同实体类
	 * @param input    电站合同入参
	 */
	public static void inputToEntity(StationContract contract, StationContractInput input) {
		contract.setStation(input.getStation());
		contract.setNo(input.getNo());
		contract.setBeginDate(input.getBeginDate());
		contract.setEndDate(input.getEndDate());
		contract.setContractPower(input.getContractPower());
		contract.setProtocolPr(input.getProtocolPr());
		contract.setAvgRadio(input.getAvgRadio());
		contract.setEfficiency(input.getEfficiency());
		contract.setMemo(input.getMemo());
	}
}
