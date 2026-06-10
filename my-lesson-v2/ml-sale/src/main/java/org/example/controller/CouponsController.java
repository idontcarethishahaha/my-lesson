package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.dto.CouponsInsertDTO;
import org.example.dto.CouponsPageDTO;
import org.example.entity.Coupons;
import org.example.entity.UserCoupons;
import org.example.service.CouponsService;
import org.example.service.UserCouponsService;
import org.example.vo.PageVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 优惠卷表 控制层。
 *
 * @author WuWenJin
 * @since v1.0.0
 */
@RestController
@Tag(name = "优惠卷表接口")
@RequestMapping("/api/v1/coupons")
public class CouponsController {

    @Autowired
    private CouponsService couponsService;

    @Autowired
    private UserCouponsService userCouponsService;

    /**
     * 添加优惠卷表。
     *
     * @param coupons 优惠卷表
     * @return {@code true} 添加成功，{@code false} 添加失败
     */
    @PostMapping("insert")
    @Operation(description="保存优惠卷表")
    public boolean save(@RequestBody @Parameter(description="优惠卷表") CouponsInsertDTO coupons) {
        return couponsService.insert(coupons);
    }

    /**
     * 根据主键删除优惠卷表。
     *
     * @param id 主键
     * @return {@code true} 删除成功，{@code false} 删除失败
     */
    @DeleteMapping("delete/{id}")
    @Operation(description="根据主键优惠卷表")
    public boolean remove(@PathVariable("id") @Parameter(description="优惠卷表主键")Long id) {
        return couponsService.removeById(id);
    }

    /**
     * 根据主键更新优惠卷表。
     *
     * @param coupons 优惠卷表
     * @return {@code true} 更新成功，{@code false} 更新失败
     */
    @PutMapping("update")
    @Operation(description="根据主键更新优惠卷表")
    public boolean update(@RequestBody @Parameter(description="优惠卷表主键")Coupons coupons) {
        return couponsService.updateById(coupons);
    }

    /**
     * 查询所有优惠卷表。
     *
     * @return 所有数据
     */
    @GetMapping("list")
    @Operation(description="查询所有优惠卷表")
    public List<Coupons> list() {
        return couponsService.list();
    }

    /**
     * 根据优惠卷表主键获取详细信息。
     *
     * @param id 优惠卷表主键
     * @return 优惠卷表详情
     */
    @GetMapping("select/{id}")
    @Operation(description="根据主键获取优惠卷表")
    public Coupons getInfo(@PathVariable("id") Long id) {
        return couponsService.getById(id);
    }

    /**
     * 分页查询优惠卷表。
     *
     * @param page 分页对象
     * @return 分页对象
     */
    @GetMapping("page")
    @Operation(description="分页查询优惠卷表")
    public PageVO<Coupons> page(@Parameter(description="分页信息") CouponsPageDTO page) {
        return couponsService.page(page);
    }

    /**
     * 根据优惠卷表口令获取详细信息。
     *
     * @param code 优惠卷表口令
     * @return 优惠卷表详情
     */
     @GetMapping("selectByCode/{code}")
     @Operation(description="根据优惠卷表口令获取优惠卷表详情")
     public Coupons getInfoByCode(@PathVariable("code") @Parameter(description = "优惠券口令") String code) {
         return couponsService.selectByCode(code);
     }

     /**
      * 查询全部可用优惠券（领券中心）
      */
    @GetMapping("simpleList")
    @Operation(description="查询全部可用优惠券（领券中心）")
    public List<Coupons> simpleList() {
         return couponsService.queryAvailableCoupons();
    }

    /**
     * 查询用户的优惠券列表
     * @param userId 用户ID
     * @return 用户优惠券列表
     */
    @GetMapping("simpleList/{userId}")
    @Operation(description="查询用户的优惠券列表")
    public List<UserCoupons> getUserCoupons(@PathVariable("userId") @Parameter(description = "用户ID") Long userId) {
        return userCouponsService.queryUserCoupons(userId);
    }

    /**
     * 查询用户的优惠券列表（另一个路径，用于"我的优惠券"页面）
     * @param userId 用户ID
     * @return 用户优惠券列表
     */
    @GetMapping("mine/{userId}")
    @Operation(description="查询用户的优惠券列表（我的优惠券）")
    public List<UserCoupons> getMyCoupons(@PathVariable("userId") @Parameter(description = "用户ID") Long userId) {
        return userCouponsService.queryUserCoupons(userId);
    }

    /**
     * 查询用户的优惠券列表（我的优惠券，支持查询参数）
     * @param userId 用户ID（可选，不传则从登录状态获取）
     * @return 用户优惠券列表
     */
    @GetMapping("mine")
    @Operation(description="查询用户的优惠券列表（我的优惠券）")
    public List<UserCoupons> getMyCouponsByParam(@RequestParam(value = "userId", required = false) @Parameter(description = "用户ID") Long userId) {
        // 如果没有传userId，从登录状态获取（当前暂时写死为1）
        if (userId == null) {
            userId = 3L; // 实际项目中应该是 SecurityUtil.getUserId() 或类似方式
        }
        return userCouponsService.queryUserCoupons(userId);
    }

    /**
     * 用户领取优惠券（用户ID从登录状态获取）
     * @param couponsId 优惠券ID
     * @return 是否领取成功
     */
    @PostMapping("receive/{couponsId}")
    @Operation(description="用户领取优惠券")
    public boolean receiveCoupon(@PathVariable("couponsId") @Parameter(description = "优惠券ID") Long couponsId) {
        // 从登录状态获取用户ID（这里暂时写死为1，实际应从token解析）
        Long userId = 3L; // 实际项目中应该是 SecurityUtil.getUserId() 或类似方式
        return userCouponsService.receiveCoupon(userId, couponsId);
    }

    /**
     * 用户领取优惠券（备用路径，支持路径参数）
     * @param userId 用户ID
     * @param couponsId 优惠券ID
     * @return 是否领取成功
     */
    @PostMapping("receive/{userId}/{couponsId}")
    @Operation(description="用户领取优惠券（路径参数版）")
    public boolean receiveCouponPath(@PathVariable("userId") @Parameter(description = "用户ID") Long userId,
                                     @PathVariable("couponsId") @Parameter(description = "优惠券ID") Long couponsId) {
        return userCouponsService.receiveCoupon(userId, couponsId);
    }
}