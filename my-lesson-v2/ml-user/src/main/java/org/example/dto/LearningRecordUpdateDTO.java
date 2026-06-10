package org.example.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 学习记录更新 DTO。
 *
 * @author WuWenJin
 * @since v1.0.0
 */
@Data
@Schema(description = "学习记录更新 DTO")
public class LearningRecordUpdateDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户ID")
    @NotNull(message = "用户ID不能为空")
    private Long fkUserId;

    @Schema(description = "课程ID")
    @NotNull(message = "课程ID不能为空")
    private Long fkCourseId;

    @Schema(description = "课程标题")
    private String courseTitle;

    @Schema(description = "课程封面图")
    private String courseCover;

    @Schema(description = "学习进度（百分比）")
    private Integer progress;

    @Schema(description = "上次学到的章节名称")
    private String lastEpisode;

    @Schema(description = "上次学到的章节ID")
    private Long lastEpisodeId;

    @Schema(description = "上次观看时间点（秒）")
    private Integer currentTime;

    @Schema(description = "观看时长增量（秒）")
    private Integer watchTimeIncrement;
}
