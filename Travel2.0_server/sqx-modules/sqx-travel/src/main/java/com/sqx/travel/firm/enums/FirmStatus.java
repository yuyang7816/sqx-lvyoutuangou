package com.sqx.travel.firm.enums;

/**
 * @author chengming
 * @since 2024/8/9
 */
public enum FirmStatus {
    ENABLE(1, "正常"),
    DISABLE(2, "禁用"),
    EXAMINE(3, "待审核")

    ;

    private final Integer code;
    private final String desc;

    FirmStatus(Integer code, String desc) {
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
