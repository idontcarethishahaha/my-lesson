package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.example.dto.LearningRecordUpdateDTO;
import org.example.entity.LearningRecord;
import org.example.result.Result;
import org.example.service.LearningRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 学习记录 控制层。
 *
 * @author WuWenJin
 * @since v1.0.0
 */
@RestController
@Tag(name = "学习记录接口")
@RequestMapping("/api/v1/user/learning-record")
public class LearningRecordController {

    @Resource
    private LearningRecordService learningRecordService;

    /**
     * 获取用户的学习记录列表
     *
     * @param userId 用户ID
     * @return 学习记录列表
     */
    @GetMapping
    @Operation(description = "获取用户学习记录列表")
    public Result<List<LearningRecord>> getByUserId(@Parameter(description = "用户ID") @RequestParam Long userId) {
        List<LearningRecord> records = learningRecordService.getByUserId(userId);
        return new Result<>(records);
    }

    /**
     * 获取用户某个课程的学习记录
     *
     * @param userId   用户ID
     * @param courseId 课程ID
     * @return 学习记录
     */
    @GetMapping("/course")
    @Operation(description = "获取用户某个课程的学习记录")
    public Result<LearningRecord> getByCourseId(
            @Parameter(description = "用户ID") @RequestParam Long userId,
            @Parameter(description = "课程ID") @RequestParam Long courseId) {
        LearningRecord record = learningRecordService.getByUserIdAndCourseId(userId, courseId);
        return new Result<>(record);
    }

    /**
     * 更新或创建学习记录
     *
     * @param dto 学习记录数据
     * @return 是否成功
     */
    @PostMapping
    @Operation(description = "更新或创建学习记录")
    public Result<Boolean> saveOrUpdate(@RequestBody @Parameter(description = "学习记录数据") LearningRecordUpdateDTO dto) {
        boolean success = learningRecordService.saveOrUpdateRecord(dto);
        return new Result<>(success);
    }
}
