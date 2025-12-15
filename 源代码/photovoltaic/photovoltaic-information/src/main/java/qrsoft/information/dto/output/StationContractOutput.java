package qrsoft.information.dto.output;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.StationContract;

import java.util.Date;

@Data
public class StationContractOutput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty(value = "所属电站ID", example = "0")
	private Integer station;

	@ApiModelProperty("电站简略信息")
	private StationSimpleOutput stationObj;

	@ApiModelProperty("合同编号")
	private String no;

	@ApiModelProperty("合同开始日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date beginDate;

	@ApiModelProperty("合同结束日期")
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date endDate;

	@ApiModelProperty("合同发电量")
	private Double contractPower;

	@ApiModelProperty("协议效能比")
	private Double protocolPr;

	@ApiModelProperty("预计年均辐照值")
	private Double avgRadio;

	@ApiModelProperty("模拟系统效率")
	private Double efficiency;

	@ApiModelProperty("备注")
	private String memo;

	/**
	 * 电站合同实体类转电站合同出参
	 *
	 * @param contract 电站合同实体类
	 * @return 电站合同出参
	 */
	public static StationContractOutput entityToOutput(StationContract contract) {
		StationContractOutput output = new StationContractOutput();
		output.setId(contract.getId());
		output.setStation(contract.getStation());
		output.setNo(contract.getNo());
		output.setContractPower(contract.getContractPower());
		output.setProtocolPr(contract.getProtocolPr());
		output.setAvgRadio(contract.getAvgRadio());
		output.setBeginDate(contract.getBeginDate());
		output.setEndDate(contract.getEndDate());
		output.setEfficiency(contract.getEfficiency());
		output.setMemo(contract.getMemo());
		return output;
	}
}
