package org.example.service;

import com.mybatisflex.core.service.IService;
import org.example.entity.Coupons;
import org.example.entity.UserCoupons;

import java.util.List;

/**
 * 用户优惠券关联表 服务层。
 *
 * @author WuWenJin
 * @since v1.0.0
 */
public interface UserCouponsService extends IService<UserCoupons> {

    /**
     * 用户领取优惠券
     *
     * @param userId   用户ID
     * @param couponsId 优惠券ID
     * @return 是否领取成功
     */
    boolean receiveCoupons(Long userId, Long couponsId);

    /**
     * 查询用户可用的优惠券列表
     *
     * @param userId 用户ID
     * @return 可用优惠券列表
     */
    List<Coupons> queryAvailableUserCoupons(Long userId);

    /**
     * 查询用户可用的优惠券列表（针对指定课程）
     *
     * @param userId   用户ID
     * @param courseId 课程ID（可为null）
     * @return 可用优惠券列表
     */
    List<Coupons> queryAvailableUserCoupons(Long userId, Long courseId);

    /**
     * 使用优惠券
     *
     * @param userCouponsId 用户优惠券ID
     * @param orderId       订单ID
     * @return 是否使用成功
     */
    boolean useCoupons(Long userCouponsId, Long orderId);

    /**
     * 查询用户的优惠券列表
     *
     * @param userId 用户ID
     * @return 用户优惠券列表
     */
    List<UserCoupons> queryUserCoupons(Long userId);

    /**
     * 查询用户已领取的优惠券数量
     *
     * @param userId    用户ID
     * @param couponsId 优惠券ID
     * @return 已领取数量
     */
    int countByUserIdAndCouponsId(Long userId, Long couponsId);

    /**
     * 检查用户是否可以领取优惠券
     *
     * @param userId    用户ID
     * @param couponsId 优惠券ID
     * @return 是否可以领取
     */
    boolean canReceive(Long userId, Long couponsId);

    /**
     * 计算优惠券抵扣金额
     *
     * @param coupons     优惠券信息
     * @param totalAmount 订单总金额
     * @return 抵扣金额
     */
    Double calculateDiscount(Coupons coupons, Double totalAmount);

    /**
     * 用户领取优惠券（简化版本，用于Controller）
     *
     * @param userId    用户ID
     * @param couponsId 优惠券ID
     * @return 是否领取成功
     */
    boolean receiveCoupon(Long userId, Long couponsId);
}