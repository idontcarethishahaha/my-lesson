package org.example.service.impl;

import com.mybatisflex.core.query.QueryChain;
import com.mybatisflex.core.update.UpdateChain;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.example.entity.Coupons;
import org.example.entity.UserCoupons;
import org.example.exception.ServiceException;
import org.example.mapper.CouponsMapper;
import org.example.mapper.UserCouponsMapper;
import org.example.result.ResultCode;
import org.example.service.UserCouponsService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static com.mybatisflex.core.query.QueryMethods.currentTimestamp;
import static org.example.entity.table.CouponsTableDef.COUPONS;
import static org.example.entity.table.UserCouponsTableDef.USER_COUPONS;

/**
 * 用户优惠券关联表 服务层实现。
 *
 * @author WuWenJin
 * @since v1.0.0
 */
@Service
public class UserCouponsServiceImpl extends ServiceImpl<UserCouponsMapper, UserCoupons> implements UserCouponsService {

    @Resource
    private CouponsMapper couponsMapper;

    @Override
    public boolean canReceive(Long userId, Long couponsId) {
        // 查询优惠券信息
        Coupons coupons = couponsMapper.selectOneById(couponsId);
        if (coupons == null) {
            throw new ServiceException(ResultCode.COUPONS_NOT_FOUND, "优惠券不存在");
        }

        // 检查优惠券是否在有效期内
        LocalDateTime now = LocalDateTime.now();
        if (coupons.getStartTime() == null || coupons.getEndTime() == null) {
            return false;
        }
        if (coupons.getStartTime().isAfter(now) || coupons.getEndTime().isBefore(now)) {
            return false;
        }

        // 检查是否已经领取过（每人限领一张）
        int receivedCount = countByUserIdAndCouponsId(userId, couponsId);
        if (receivedCount >= 1) {
            return false;
        }

        return true;
    }

    @Override
    public boolean receiveCoupons(Long userId, Long couponsId) {
        // 检查是否可以领取
        if (!canReceive(userId, couponsId)) {
            throw new ServiceException(ResultCode.COUPONS_RECEIVE_FAILED, "无法领取该优惠券");
        }

        // 创建用户优惠券记录
        UserCoupons userCoupons = UserCoupons.builder()
                .fkUserId(userId)
                .fkCouponsId(couponsId)
                .status(0) // 0-未使用
                .created(LocalDateTime.now())
                .updated(LocalDateTime.now())
                .build();

        // 保存用户优惠券关联记录
        if (!save(userCoupons)) {
            throw new ServiceException(ResultCode.MYSQL_ERROR, "领取优惠券失败");
        }

        return true;
    }

    @Override
    public List<UserCoupons> queryUserCoupons(Long userId) {
        // 查询用户的优惠券（包括已使用和未使用的）
        return QueryChain.of(mapper)
                .where(USER_COUPONS.FK_USER_ID.eq(userId))
                .list();
    }

    @Override
    public int countByUserIdAndCouponsId(Long userId, Long couponsId) {
        long count = QueryChain.of(mapper)
                .where(USER_COUPONS.FK_USER_ID.eq(userId))
                .and(USER_COUPONS.FK_COUPONS_ID.eq(couponsId))
                .count();
        return (int) count;
    }

    @Override
    public boolean receiveCoupon(Long userId, Long couponsId) {
        return receiveCoupons(userId, couponsId);
    }

    @Override
    public List<Coupons> queryAvailableUserCoupons(Long userId) {
        return queryAvailableUserCoupons(userId, null);
    }

    @Override
    public List<Coupons> queryAvailableUserCoupons(Long userId, Long courseId) {
        // 查询用户未使用的优惠券ID
        List<Long> couponsIds = QueryChain.of(mapper)
                .select(USER_COUPONS.FK_COUPONS_ID)
                .where(USER_COUPONS.FK_USER_ID.eq(userId))
                .and(USER_COUPONS.STATUS.eq(0)) // 未使用
                .listAs(Long.class);

        if (couponsIds.isEmpty()) {
            return List.of();
        }

        // 查询优惠券详情，筛选在有效期内的
        return QueryChain.of(couponsMapper)
                .where(COUPONS.ID.in(couponsIds))
                .and(COUPONS.START_TIME.lt(currentTimestamp()))
                .and(COUPONS.END_TIME.gt(currentTimestamp()))
                .list();
    }

    @Override
    public boolean useCoupons(Long userCouponsId, Long orderId) {
        // 查询用户优惠券
        UserCoupons userCoupons = mapper.selectOneById(userCouponsId);
        if (userCoupons == null) {
            throw new ServiceException(ResultCode.COUPONS_NOT_FOUND, "用户优惠券不存在");
        }

        if (userCoupons.getStatus() != 0) {
            throw new ServiceException(ResultCode.COUPONS_NOT_AVAILABLE, "优惠券不可用");
        }

        // 更新使用状态
        return UpdateChain.of(mapper)
                .set(USER_COUPONS.STATUS, 1) // 1-已使用
                .set(USER_COUPONS.USED_TIME, LocalDateTime.now())
                .set(USER_COUPONS.FK_ORDER_ID, orderId)
                .set(USER_COUPONS.UPDATED, LocalDateTime.now())
                .where(USER_COUPONS.ID.eq(userCouponsId))
                .update();
    }

    @Override
    public Double calculateDiscount(Coupons coupons, Double totalAmount) {
        if (coupons == null || totalAmount == null || totalAmount <= 0) {
            return 0.0;
        }
        
        // 简单版本：直接返回优惠券金额作为抵扣（无门槛券模式）
        double discount = coupons.getCpPrice() != null ? coupons.getCpPrice() : 0.0;
        
        // 折扣金额不能超过订单总金额
        return Math.min(discount, totalAmount);
    }
}