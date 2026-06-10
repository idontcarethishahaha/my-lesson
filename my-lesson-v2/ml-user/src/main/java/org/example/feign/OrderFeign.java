package org.example.feign;

import org.example.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Set;

/**
 * 订单服务 Feign 客户端。
 *
 * @author WuWenJin
 * @since v1.0.0
 */
@FeignClient(name = "ml-order", path = "/api/v1/order")
public interface OrderFeign {

    /**
     * 获取用户购买的课程ID集合
     *
     * @param userId 用户ID
     * @return 课程ID集合
     */
    @GetMapping("purchased-courses/{userId}")
    Result<Set<Long>> getPurchasedCourseIds(@PathVariable("userId") Long userId);
}
