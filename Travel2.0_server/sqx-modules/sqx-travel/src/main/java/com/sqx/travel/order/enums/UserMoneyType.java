package com.sqx.travel.order.enums;

/**
 * @author chengming
 * @since 2024/8/8
 */
public enum UserMoneyType {

    /**
     * 用户钱包余额操作类型 1增加 2减少
     */
    ADD(1, "增加"),
    DEDUCT(2, "减少")
    ;

    private final Integer code;
    private final String desc;

    UserMoneyType(Integer code, String desc) {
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
