package org.example.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

import java.io.Serial;

/**
 * 用户优惠券关联表 表定义层。
 *
 * @author WuWenJin
 * @since v1.0.0
 */
public class UserCouponsTableDef extends TableDef {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户优惠券关联表
     */
    public static final UserCouponsTableDef USER_COUPONS = new UserCouponsTableDef();

    /**
     * 主键
     */
    public final QueryColumn ID = new QueryColumn(this, "id");

    /**
     * 用户ID
     */
    public final QueryColumn FK_USER_ID = new QueryColumn(this, "fk_user_id");

    /**
     * 优惠券ID
     */
    public final QueryColumn FK_COUPONS_ID = new QueryColumn(this, "fk_coupons_id");

    /**
     * 使用状态：0-未使用，1-已使用，2-已过期
     */
    public final QueryColumn STATUS = new QueryColumn(this, "status");

    /**
     * 使用时间
     */
    public final QueryColumn USED_TIME = new QueryColumn(this, "used_time");

    /**
     * 订单ID（使用后关联）
     */
    public final QueryColumn FK_ORDER_ID = new QueryColumn(this, "fk_order_id");

    /**
     * 创建时间
     */
    public final QueryColumn CREATED = new QueryColumn(this, "created");

    /**
     * 0未删除，1已删除
     */
    public final QueryColumn DELETED = new QueryColumn(this, "deleted");

    /**
     * 修改时间
     */
    public final QueryColumn UPDATED = new QueryColumn(this, "updated");

    /**
     * 数据版本
     */
    public final QueryColumn VERSION = new QueryColumn(this, "version");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, FK_USER_ID, FK_COUPONS_ID, STATUS, USED_TIME, FK_ORDER_ID, VERSION, CREATED, UPDATED};

    public UserCouponsTableDef() {
        super("ml_sms", "user_coupons");
    }

    private UserCouponsTableDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public UserCouponsTableDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new UserCouponsTableDef("ml_sms", "user_coupons", alias));
    }

}
