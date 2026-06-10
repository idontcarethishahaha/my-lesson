-- learning_record
create table ml_ums.learning_record
(
    `id`              bigint auto_increment               comment '主键' primary key,
    `fk_user_id`      bigint                              comment '用户ID，用户表外键',
    `fk_course_id`    bigint                              comment '课程ID，课程表外键',
    `course_title`    varchar(128)  not null default ''   comment '课程标题（冗余）',
    `course_cover`    varchar(256)  not null default ''   comment '课程封面图（冗余）',
    `progress`        int            not null default 0    comment '学习进度（百分比）',
    `last_episode`    varchar(128)  not null default ''   comment '上次学到的章节名称',
    `last_episode_id` bigint                              comment '上次学到的章节ID',
    `watch_time`      int            not null default 0    comment '累计观看时长（秒）',
    `version`         bigint         not null default 0    comment '数据版本',
    `deleted`         tinyint        not null default 0    comment '0未删除，1已删除',
    `created`         datetime       not null default current_timestamp comment '创建时间',
    `updated`         datetime       not null default current_timestamp comment '修改时间'
) comment '学习记录表';

-- 索引
create index idx_learning_record_user_id on ml_ums.learning_record(fk_user_id);
create index idx_learning_record_course_id on ml_ums.learning_record(fk_course_id);
