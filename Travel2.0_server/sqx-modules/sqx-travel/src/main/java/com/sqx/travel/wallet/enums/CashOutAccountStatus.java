package com.sqx.travel.wallet.enums;

/**
 * @author chengming
 * @since 2024/7/30
 */
public enum CashOutAccountStatus {

    ENABLE(1, "启用"),
    DISABLE(2, "禁用")
    ;

    private final Integer code;
    private final String desc;

    CashOutAccountStatus(Integer code, String desc) {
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
