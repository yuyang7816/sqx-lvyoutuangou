package com.sqx.travel.coupon.enums;

/**
 * @author chengming
 * @since 2024/8/13
 */
public enum CouponStatus {

    /**
     * 优惠券状态
     * 是否启用 0未启用 1已启用
     */
    ENABLE(1, "已启用"),
    DISABLE(0, "未启用")
    ;

    private final Integer code;
    private final String desc;

    CouponStatus(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer code() {
        return code;
    }

    public String desc() {
        return desc;
    }
}
