package org.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.mybatisflex.core.query.QueryChain;
import com.mybatisflex.core.update.UpdateChain;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.LearningRecordInsertDTO;
import org.example.dto.LearningRecordUpdateDTO;
import org.example.entity.LearningRecord;
import org.example.feign.CourseFeign;
import org.example.feign.OrderFeign;
import org.example.mapper.LearningRecordMapper;
import org.example.result.Result;
import org.example.service.LearningRecordService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.example.entity.table.LearningRecordTableDef.LEARNING_RECORD;

/**
 * 学习记录表 服务层实现。
 *
 * @author WuWenJin
 * @since v1.0.0
 */
@Slf4j
@Service
public class LearningRecordServiceImpl extends ServiceImpl<LearningRecordMapper, LearningRecord> implements LearningRecordService {

    @Resource
    private CourseFeign courseFeign;

    @Resource
    private OrderFeign orderFeign;

    @Override
    public List<LearningRecord> getByUserId(Long userId) {
        if (userId == null || userId <= 0) {
            log.warn("用户ID无效: {}", userId);
            return new ArrayList<>();
        }

        try {
            // 获取用户购买的课程ID集合
            Result<Set<Long>> purchasedCoursesResult = orderFeign.getPurchasedCourseIds(userId);
            Set<Long> purchasedCourseIds = purchasedCoursesResult != null && purchasedCoursesResult.getData() != null
                    ? purchasedCoursesResult.getData()
                    : Set.of();

            log.info("用户 {} 购买了 {} 门课程", userId, purchasedCourseIds.size());

            // 如果没有购买任何课程，直接返回空列表
            if (CollUtil.isEmpty(purchasedCourseIds)) {
                log.info("用户 {} 没有购买任何课程", userId);
                return new ArrayList<>();
            }

            // 查询用户所有学习记录
            List<LearningRecord> allRecords = QueryChain.of(mapper)
                    .where(LEARNING_RECORD.FK_USER_ID.eq(userId))
                    .orderBy(LEARNING_RECORD.UPDATED.desc())
                    .list();

            // 获取已有学习记录的课程ID
            Set<Long> recordedCourseIds = allRecords.stream()
                    .map(LearningRecord::getFkCourseId)
                    .collect(Collectors.toSet());

            // 找出购买了但没有学习记录的课程
            Set<Long> missingCourseIds = purchasedCourseIds.stream()
                    .filter(courseId -> !recordedCourseIds.contains(courseId))
                    .collect(Collectors.toSet());

            log.info("用户 {} 有 {} 门课程没有学习记录，需要创建默认记录", userId, missingCourseIds.size());

            // 为这些课程创建默认学习记录
            for (Long courseId : missingCourseIds) {
                LearningRecord defaultRecord = new LearningRecord();
                defaultRecord.setFkUserId(userId);
                defaultRecord.setFkCourseId(courseId);
                defaultRecord.setProgress(0);
                defaultRecord.setWatchTime(0);
                defaultRecord.setLastEpisode("未开始");
                defaultRecord.setCreated(LocalDateTime.now());
                defaultRecord.setUpdated(LocalDateTime.now());

                // 尝试从课程服务获取课程信息
                try {
                    Result<org.example.entity.Course> courseResult = courseFeign.getInfo(courseId);
                    if (courseResult != null && courseResult.getData() != null) {
                        org.example.entity.Course course = courseResult.getData();
                        defaultRecord.setCourseTitle(course.getTitle());
                        defaultRecord.setCourseCover(course.getCover());
                    }
                } catch (Exception e) {
                    log.warn("获取课程信息失败: {}", e.getMessage());
                }

                save(defaultRecord);
                allRecords.add(defaultRecord);
            }

            // 过滤出已购买课程的学习记录
            List<LearningRecord> filteredRecords = allRecords.stream()
                    .filter(record -> purchasedCourseIds.contains(record.getFkCourseId()))
                    .collect(Collectors.toList());

            log.info("用户 {} 最终有 {} 条学习记录", userId, filteredRecords.size());
            return filteredRecords;
        } catch (Exception e) {
            log.error("获取用户学习记录失败，userId: {}", userId, e);
            // 如果调用失败，返回空列表
            return new ArrayList<>();
        }
    }

    @Override
    public LearningRecord getByUserIdAndCourseId(Long userId, Long courseId) {
        return QueryChain.of(mapper)
                .where(LEARNING_RECORD.FK_USER_ID.eq(userId))
                .and(LEARNING_RECORD.FK_COURSE_ID.eq(courseId))
                .one();
    }

    @Override
    public boolean saveOrUpdateRecord(LearningRecordUpdateDTO dto) {
        Long userId = dto.getFkUserId();
        Long courseId = dto.getFkCourseId();

        // 查询是否已存在学习记录
        LearningRecord existingRecord = getByUserIdAndCourseId(userId, courseId);

        if (existingRecord != null) {
            // 更新现有记录
            if (dto.getProgress() != null) {
                existingRecord.setProgress(dto.getProgress());
            }
            if (StrUtil.isNotBlank(dto.getLastEpisode())) {
                existingRecord.setLastEpisode(dto.getLastEpisode());
            }
            if (dto.getLastEpisodeId() != null) {
                existingRecord.setLastEpisodeId(dto.getLastEpisodeId());
            }
            if (dto.getCurrentTime() != null) {
                existingRecord.setCurrentTime(dto.getCurrentTime());
            }
            if (dto.getWatchTimeIncrement() != null && dto.getWatchTimeIncrement() > 0) {
                existingRecord.setWatchTime((existingRecord.getWatchTime() != null ? existingRecord.getWatchTime() : 0) + dto.getWatchTimeIncrement());
            }
            if (StrUtil.isNotBlank(dto.getCourseTitle())) {
                existingRecord.setCourseTitle(dto.getCourseTitle());
            }
            if (StrUtil.isNotBlank(dto.getCourseCover())) {
                existingRecord.setCourseCover(dto.getCourseCover());
            }
            existingRecord.setUpdated(LocalDateTime.now());
            return updateById(existingRecord);
        } else {
            // 创建新记录
            LearningRecord record = BeanUtil.copyProperties(dto, LearningRecord.class);
            record.setProgress(dto.getProgress() != null ? dto.getProgress() : 0);
            record.setWatchTime(dto.getWatchTimeIncrement() != null ? dto.getWatchTimeIncrement() : 0);
            record.setCreated(LocalDateTime.now());
            record.setUpdated(LocalDateTime.now());

            // 如果没有提供课程标题和封面，从课程服务获取
            if (StrUtil.isBlank(record.getCourseTitle()) || StrUtil.isBlank(record.getCourseCover())) {
                try {
                    Result<org.example.entity.Course> courseResult = courseFeign.getInfo(courseId);
                    if (courseResult != null && courseResult.getData() != null) {
                        org.example.entity.Course course = courseResult.getData();
                        if (StrUtil.isBlank(record.getCourseTitle())) {
                            record.setCourseTitle(course.getTitle());
                        }
                        if (StrUtil.isBlank(record.getCourseCover())) {
                            record.setCourseCover(course.getCover());
                        }
                    }
                } catch (Exception e) {
                    log.warn("获取课程信息失败: {}", e.getMessage());
                }
            }

            return save(record);
        }
    }
}
