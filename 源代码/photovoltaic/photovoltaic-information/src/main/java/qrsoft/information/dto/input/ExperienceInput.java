package qrsoft.information.dto.input;

import java.util.Date;

import javax.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import qrsoft.common.entity.Experience;

/**
 * @ClassName ExperienceInput
 * @Description 经验输入类
 * @Author HL
 */
@Data
public class ExperienceInput {

	@ApiModelProperty(value = "主键id", example = "0")
	private Integer id;

	@ApiModelProperty(value = "标题")
	@NotBlank(message = "标题不能为空")
	private String title;

	@ApiModelProperty(value = "内容")
	private String content;

	@ApiModelProperty(value = "文件")
	private String experienceFile;

	@ApiModelProperty(value = "创建日期")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date createTime;

	/**
	 * 保存/修改入参转实体类
	 *
	 * @param experience 实体类
	 * @param input      入参
	 * @return 实体类
	 */
	public static Experience inputToEntity(Experience experience, ExperienceInput input) {
		if (experience == null)
			experience = new Experience();
		experience.setContent(input.getContent());
		experience.setCreateTime(experience.getCreateTime() == null ? input.getCreateTime() : experience.getCreateTime());
		experience.setExperienceFile(input.getExperienceFile());
		experience.setId(input.getId());
		experience.setTitle(input.getTitle());
		return experience;
	}

}
