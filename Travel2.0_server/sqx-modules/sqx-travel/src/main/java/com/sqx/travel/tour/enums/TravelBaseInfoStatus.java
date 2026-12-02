package com.sqx.travel.tour.enums;

/**
 * @author chengming
 * @since 2024/8/6
 */
public enum TravelBaseInfoStatus {
    /**
     * 状态 1正常 2下架
     */
    ENABLE(1, "正常"),
    DISABLE(2, "下架")
    ;

    private final Integer code;
    private final String desc;

    TravelBaseInfoStatus(Integer code, String desc) {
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
