package org.example.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户优惠券关联表 实体类。
 *
 * @author WuWenJin
 * @since v1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "用户优惠券关联表")
@Table(value = "user_coupons", schema = "ml_sms")
public class UserCoupons implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @Id(keyType = KeyType.Auto)
    @Schema(description = "主键")
    private Long id;

    /**
     * 用户ID
     */
    @Schema(description = "用户ID")
    private Long fkUserId;

    /**
     * 优惠券ID
     */
    @Schema(description = "优惠券ID")
    private Long fkCouponsId;

    /**
     * 使用状态：0-未使用，1-已使用，2-已过期
     */
    @Schema(description = "使用状态：0-未使用，1-已使用，2-已过期")
    private Integer status;

    /**
     * 使用时间
     */
    @Schema(description = "使用时间")
    private LocalDateTime usedTime;

    /**
     * 订单ID（使用后关联）
     */
    @Schema(description = "订单ID（使用后关联）")
    private Long fkOrderId;

    /**
     * 数据版本
     */
    @Column(version = true)
    @Schema(description = "数据版本")
    private Long version;

    /**
     * 0未删除，1已删除
     */
    @Column(isLogicDelete = true)
    @Schema(description = "0未删除，1已删除")
    private Integer deleted;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime created;

    /**
     * 修改时间
     */
    @Schema(description = "修改时间")
    private LocalDateTime updated;

}
