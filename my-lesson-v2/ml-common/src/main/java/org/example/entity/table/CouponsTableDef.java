package org.example.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

import java.io.Serial;

/**
 * 优惠卷表 表定义层。
 *
 * @author WuWenJin
 * @since v1.0.0
 */
public class CouponsTableDef extends TableDef {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 优惠卷表
     */
    public static final CouponsTableDef COUPONS = new CouponsTableDef();

    /**
     * 主键
     */
    public final QueryColumn ID = new QueryColumn(this, "id");

    /**
     * 兑换码
     */
    public final QueryColumn CODE = new QueryColumn(this, "code");

    /**
     * 描述
     */
    public final QueryColumn INFO = new QueryColumn(this, "info");

    /**
     * 标题
     */
    public final QueryColumn TITLE = new QueryColumn(this, "title");

    /**
     * 优惠金额，单位分
     */
    public final QueryColumn CP_PRICE = new QueryColumn(this, "cp_price");

    /**
     * 优惠券类型：1-满减券，2-折扣券，3-无门槛券
     */
    public final QueryColumn CP_TYPE = new QueryColumn(this, "cp_type");

    /**
     * 最低消费金额（满减券使用），单位分
     */
    public final QueryColumn MIN_AMOUNT = new QueryColumn(this, "min_amount");

    /**
     * 折扣比例（折扣券使用），如85表示85折
     */
    public final QueryColumn DISCOUNT = new QueryColumn(this, "discount");

    /**
     * 适用课程ID，为空表示通用券
     */
    public final QueryColumn FK_COURSE_ID = new QueryColumn(this, "fk_course_id");

    /**
     * 发放数量，-1表示不限量
     */
    public final QueryColumn TOTAL_COUNT = new QueryColumn(this, "total_count");

    /**
     * 已领取数量
     */
    public final QueryColumn RECEIVED_COUNT = new QueryColumn(this, "received_count");

    /**
     * 每人限领数量
     */
    public final QueryColumn PER_USER_LIMIT = new QueryColumn(this, "per_user_limit");

    /**
     * 创建时间
     */
    public final QueryColumn CREATED = new QueryColumn(this, "created");

    /**
     * 0未删除，1已删除
     */
    public final QueryColumn DELETED = new QueryColumn(this, "deleted");

    /**
     * 优惠卷失效时间
     */
    public final QueryColumn END_TIME = new QueryColumn(this, "end_time");

    /**
     * 修改时间
     */
    public final QueryColumn UPDATED = new QueryColumn(this, "updated");

    /**
     * 数据版本
     */
    public final QueryColumn VERSION = new QueryColumn(this, "version");

    /**
     * 优惠卷生效时间
     */
    public final QueryColumn START_TIME = new QueryColumn(this, "start_time");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, CODE, TITLE, CP_PRICE, CP_TYPE, MIN_AMOUNT, DISCOUNT, FK_COURSE_ID, TOTAL_COUNT, RECEIVED_COUNT, PER_USER_LIMIT, INFO, START_TIME, END_TIME, VERSION, CREATED, UPDATED};

    public CouponsTableDef() {
        super("ml_sms", "coupons");
    }

    private CouponsTableDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public CouponsTableDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new CouponsTableDef("ml_sms", "coupons", alias));
    }

}
