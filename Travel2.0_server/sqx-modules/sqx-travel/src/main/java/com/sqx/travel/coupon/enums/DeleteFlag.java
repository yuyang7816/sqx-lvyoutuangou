package com.sqx.travel.coupon.enums;

/**
 * @author chengming
 * @since 2024/8/13
 */
public enum DeleteFlag {
    DELETE(-1, "已删除"),
    NOT_DELETE(0, "未删除")
    ;

    private final Integer code;
    private final String desc;

    DeleteFlag(Integer code, String desc) {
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
