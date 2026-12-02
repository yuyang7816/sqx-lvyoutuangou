package com.sqx.travel.order.enums;

/**
 * @author chengming
 * @since 2025/12/19
 */
public enum VerifyStatus {
    // 结算状态 0=未结算 1=待结算 2=已结算
    UNSETTLED(0, "未结算"),
    WAIT(1, "待结算"),
    SETTLED(2, "已结算"),
    ;

    private final Integer code;
    private final String desc;

    VerifyStatus(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
