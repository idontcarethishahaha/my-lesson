package org.example.feign;

import org.example.entity.Coupons;
import org.example.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 营销服务 Feign 接口
 *
 * @author WuWenJin
 * @since v1.0.0
 */
@FeignClient(name = "ml-sale")
public interface SaleFeign {

    /**
     * 根据ID查询优惠券
     *
     * @param id 优惠券ID
     * @return 优惠券信息
     */
    @GetMapping("/api/v1/coupons/select/{id}")
    Result<Coupons> getCouponsById(@RequestParam("id") Long id);

    /**
     * 使用优惠券
     *
     * @param userCouponsId 用户优惠券ID
     * @param orderId       订单ID
     * @return 是否使用成功
     */
    @PostMapping("/api/v1/userCoupons/use")
    Result<Boolean> useCoupons(@RequestParam("userCouponsId") Long userCouponsId, @RequestParam("orderId") Long orderId);

    /**
     * 计算优惠券抵扣金额
     *
     * @param couponsId   优惠券ID
     * @param totalAmount 订单总金额
     * @return 抵扣金额
     */
    @GetMapping("/api/v1/userCoupons/calculateDiscount")
    Result<Double> calculateDiscount(@RequestParam("couponsId") Long couponsId, @RequestParam("totalAmount") Double totalAmount);
}
