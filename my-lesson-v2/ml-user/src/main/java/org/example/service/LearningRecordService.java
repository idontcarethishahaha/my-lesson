package org.example.service;

import com.mybatisflex.core.service.IService;
import org.example.dto.LearningRecordInsertDTO;
import org.example.dto.LearningRecordUpdateDTO;
import org.example.entity.LearningRecord;

import java.util.List;

/**
 * 学习记录表 服务层。
 *
 * @author WuWenJin
 * @since v1.0.0
 */
public interface LearningRecordService extends IService<LearningRecord> {

    /**
     * 获取用户的学习记录列表
     *
     * @param userId 用户ID
     * @return 学习记录列表
     */
    List<LearningRecord> getByUserId(Long userId);

    /**
     * 获取用户某个课程的学习记录
     *
     * @param userId   用户ID
     * @param courseId 课程ID
     * @return 学习记录
     */
    LearningRecord getByUserIdAndCourseId(Long userId, Long courseId);

    /**
     * 更新或创建学习记录
     *
     * @param dto 学习记录数据
     * @return 是否成功
     */
    boolean saveOrUpdateRecord(LearningRecordUpdateDTO dto);
}
