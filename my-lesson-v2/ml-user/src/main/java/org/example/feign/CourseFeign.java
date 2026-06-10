package org.example.feign;

import org.example.entity.Course;
import org.example.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 课程服务 Feign 客户端。
 *
 * @author WuWenJin
 * @since v1.0.0
 */
@FeignClient(name = "ml-course", path = "/api/v1/course")
public interface CourseFeign {

    /**
     * 根据ID获取课程信息
     *
     * @param id 课程ID
     * @return 课程信息
     */
    @GetMapping("select/{id}")
    Result<Course> getInfo(@PathVariable("id") Long id);
}
