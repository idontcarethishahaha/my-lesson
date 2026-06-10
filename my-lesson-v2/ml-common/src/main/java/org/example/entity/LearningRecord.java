package org.example.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 学习记录表 实体类。
 *
 * @author WuWenJin
 * @since v1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "学习记录表")
@Table(value = "learning_record", schema = "ml_ums")
public class LearningRecord implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @Id(keyType = KeyType.Auto)
    @Schema(description = "主键")
    private Long id;

    /**
     * 用户ID，用户表外键
     */
    @Schema(description = "用户ID")
    private Long fkUserId;

    /**
     * 课程ID，课程表外键
     */
    @Schema(description = "课程ID")
    private Long fkCourseId;

    /**
     * 课程标题（冗余）
     */
    @Schema(description = "课程标题")
    private String courseTitle;

    /**
     * 课程封面图（冗余）
     */
    @Schema(description = "课程封面图")
    private String courseCover;

    /**
     * 学习进度（百分比）
     */
    @Schema(description = "学习进度（百分比）")
    private Integer progress;

    /**
     * 上次学到的章节名称
     */
    @Schema(description = "上次学到的章节名称")
    private String lastEpisode;

    /**
     * 上次学到的章节ID
     */
    @Schema(description = "上次学到的章节ID")
    private Long lastEpisodeId;

    /**
     * 上次观看时间点（秒）
     */
    @Schema(description = "上次观看时间点（秒）")
    private Integer currentTime;

    /**
     * 累计观看时长（秒）
     */
    @Schema(description = "累计观看时长（秒）")
    private Integer watchTime;

    /**
     * 数据版本
     */
    @Column(version = true)
    @Schema(description = "数据版本")
    private Long version;

    /**
     * 0未删除，1已删除
     */
    @Column(isLogicDelete = true)
    @Schema(description = "0未删除，1已删除")
    private Integer deleted;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime created;

    /**
     * 修改时间
     */
    @Schema(description = "修改时间")
    private LocalDateTime updated;
}
