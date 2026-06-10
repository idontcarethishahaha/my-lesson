-- =====================================================
-- 优惠券功能升级 SQL 脚本（简化版）
-- 执行前请备份数据库
-- =====================================================

-- 创建用户优惠券关联表
USE ml_sms;

CREATE TABLE IF NOT EXISTS user_coupons (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    fk_user_id BIGINT NOT NULL COMMENT '用户ID',
    fk_coupons_id BIGINT NOT NULL COMMENT '优惠券ID',
    status INT DEFAULT 0 COMMENT '使用状态：0-未使用，1-已使用，2-已过期',
    used_time DATETIME DEFAULT NULL COMMENT '使用时间',
    fk_order_id BIGINT DEFAULT NULL COMMENT '订单ID（使用后关联）',
    version BIGINT DEFAULT 0 COMMENT '数据版本（乐观锁）',
    deleted INT DEFAULT 0 COMMENT '0未删除，1已删除',
    created DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
    INDEX idx_user_id (fk_user_id),
    INDEX idx_coupons_id (fk_coupons_id),
    INDEX idx_order_id (fk_order_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户优惠券关联表';

-- =====================================================
-- 执行完成后请验证
-- =====================================================