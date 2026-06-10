package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.entity.Coupons;
import org.example.result.Result;
import org.example.service.CouponsService;
import org.example.service.UserCouponsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户优惠券关联表 控制层。
 *
 * @author WuWenJin
 * @since v1.0.0
 */
@RestController
@Tag(name = "用户优惠券接口")
@RequestMapping("/api/v1/userCoupons")
public class UserCouponsController {

    @Autowired
    private UserCouponsService userCouponsService;

    @Autowired
    private CouponsService couponsService;

    /**
     * 用户领取优惠券
     *
     * @param userId    用户ID
     * @param couponsId 优惠券ID
     * @return 是否领取成功
     */
    @PostMapping("receive")
    @Operation(description = "用户领取优惠券")
    public Result<Boolean> receiveCoupons(
            @RequestParam("userId") @Parameter(description = "用户ID") Long userId,
            @RequestParam("couponsId") @Parameter(description = "优惠券ID") Long couponsId) {
        return new Result<>(userCouponsService.receiveCoupons(userId, couponsId));
    }

    /**
     * 查询用户可用的优惠券列表
     *
     * @param userId 用户ID
     * @return 可用优惠券列表
     */
    @GetMapping("list/{userId}")
    @Operation(description = "查询用户可用的优惠券列表")
    public Result<List<Coupons>> listAvailableCoupons(@PathVariable("userId") @Parameter(description = "用户ID") Long userId) {
        return new Result<>(userCouponsService.queryAvailableUserCoupons(userId));
    }

    /**
     * 查询用户可用的优惠券列表（针对指定课程）
     *
     * @param userId   用户ID
     * @param courseId 课程ID（可选）
     * @return 可用优惠券列表
     */
    @GetMapping("list")
    @Operation(description = "查询用户可用的优惠券列表（针对指定课程）")
    public Result<List<Coupons>> listAvailableCoupons(
            @RequestParam("userId") @Parameter(description = "用户ID") Long userId,
            @RequestParam(value = "courseId", required = false) @Parameter(description = "课程ID（可选）") Long courseId) {
        return new Result<>(userCouponsService.queryAvailableUserCoupons(userId, courseId));
    }

    /**
     * 使用优惠券
     *
     * @param userCouponsId 用户优惠券ID
     * @param orderId       订单ID
     * @return 是否使用成功
     */
    @PostMapping("use")
    @Operation(description = "使用优惠券")
    public Result<Boolean> useCoupons(
            @RequestParam("userCouponsId") @Parameter(description = "用户优惠券ID") Long userCouponsId,
            @RequestParam("orderId") @Parameter(description = "订单ID") Long orderId) {
        return new Result<>(userCouponsService.useCoupons(userCouponsId, orderId));
    }

    /**
     * 计算优惠券抵扣金额
     *
     * @param couponsId   优惠券ID
     * @param totalAmount 订单总金额
     * @return 抵扣金额
     */
    @GetMapping("calculateDiscount")
    @Operation(description = "计算优惠券抵扣金额")
    public Result<Double> calculateDiscount(
            @RequestParam("couponsId") @Parameter(description = "优惠券ID") Long couponsId,
            @RequestParam("totalAmount") @Parameter(description = "订单总金额") Double totalAmount) {
        Coupons coupons = couponsService.getById(couponsId);
        double discount = userCouponsService.calculateDiscount(coupons, totalAmount);
        return new Result<>(discount);
    }

    /**
     * 检查用户是否可以领取优惠券
     *
     * @param userId    用户ID
     * @param couponsId 优惠券ID
     * @return 是否可以领取
     */
    @GetMapping("canReceive")
    @Operation(description = "检查用户是否可以领取优惠券")
    public Result<Boolean> canReceive(
            @RequestParam("userId") @Parameter(description = "用户ID") Long userId,
            @RequestParam("couponsId") @Parameter(description = "优惠券ID") Long couponsId) {
        return new Result<>(userCouponsService.canReceive(userId, couponsId));
    }
}
