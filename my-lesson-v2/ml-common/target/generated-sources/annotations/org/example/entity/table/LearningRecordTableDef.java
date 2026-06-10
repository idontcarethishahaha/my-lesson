package org.example.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class LearningRecordTableDef extends TableDef {

    /**
     * 学习记录表 实体类。

 @author WuWenJin
 @since v1.0.0
     */
    public static final LearningRecordTableDef LEARNING_RECORD = new LearningRecordTableDef();

    /**
     * 主键
     */
    public final QueryColumn ID = new QueryColumn(this, "id");

    /**
     * 创建时间
     */
    public final QueryColumn CREATED = new QueryColumn(this, "created");

    /**
     * 0未删除，1已删除
     */
    public final QueryColumn DELETED = new QueryColumn(this, "deleted");

    /**
     * 修改时间
     */
    public final QueryColumn UPDATED = new QueryColumn(this, "updated");

    /**
     * 数据版本
     */
    public final QueryColumn VERSION = new QueryColumn(this, "version");

    /**
     * 用户ID，用户表外键
     */
    public final QueryColumn FK_USER_ID = new QueryColumn(this, "fk_user_id");

    /**
     * 学习进度（百分比）
     */
    public final QueryColumn PROGRESS = new QueryColumn(this, "progress");

    /**
     * 累计观看时长（秒）
     */
    public final QueryColumn WATCH_TIME = new QueryColumn(this, "watch_time");

    /**
     * 课程ID，课程表外键
     */
    public final QueryColumn FK_COURSE_ID = new QueryColumn(this, "fk_course_id");

    /**
     * 课程封面图（冗余）
     */
    public final QueryColumn COURSE_COVER = new QueryColumn(this, "course_cover");

    /**
     * 课程标题（冗余）
     */
    public final QueryColumn COURSE_TITLE = new QueryColumn(this, "course_title");

    /**
     * 上次观看时间点（秒）
     */
    public final QueryColumn CURRENT_TIME = new QueryColumn(this, "current_time");

    /**
     * 上次学到的章节名称
     */
    public final QueryColumn LAST_EPISODE = new QueryColumn(this, "last_episode");

    /**
     * 上次学到的章节ID
     */
    public final QueryColumn LAST_EPISODE_ID = new QueryColumn(this, "last_episode_id");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, CREATED, UPDATED, VERSION, FK_USER_ID, PROGRESS, WATCH_TIME, FK_COURSE_ID, COURSE_COVER, COURSE_TITLE, CURRENT_TIME, LAST_EPISODE, LAST_EPISODE_ID};

    public LearningRecordTableDef() {
        super("ml_ums", "learning_record");
    }

    private LearningRecordTableDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public LearningRecordTableDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new LearningRecordTableDef("ml_ums", "learning_record", alias));
    }

}
