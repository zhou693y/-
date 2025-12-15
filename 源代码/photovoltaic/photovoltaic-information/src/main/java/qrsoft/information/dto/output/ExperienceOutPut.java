package qrsoft.information.dto.output;

import java.util.Date;

import javax.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.Experience;

/**
 * @ClassName ExperienceOutPut
 * @Description 经验输出类
 * @Author HL
 */
@Data
public class ExperienceOutPut {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty(value = "标题")
	@NotBlank(message = "标题不能为空")
	private String title;

	@ApiModelProperty(value = "内容")
	private String content;

	@ApiModelProperty(value = "文件")
	private String experienceFile;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@ApiModelProperty(value = "创建日期")
	private Date createTime;

	/**
	 * 实体类转返回值
	 *
	 * @param deviceFactory 实体类
	 * @return DeviceFactoryOutput
	 */
	public static ExperienceOutPut entityToOutput(Experience experience) {
		ExperienceOutPut output = new ExperienceOutPut();
		output.setContent(experience.getContent());
		output.setCreateTime(experience.getCreateTime());
		output.setExperienceFile(experience.getExperienceFile());
		output.setId(experience.getId());
		output.setTitle(experience.getTitle());
		return output;
	}

}
