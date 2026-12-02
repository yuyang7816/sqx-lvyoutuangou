package com.sqx.travel.tour.enums;

/**
 * @author chengming
 * @since 2024/8/6
 */

public enum TravelTimePeriodStatus {
    /**
     * 状态 1正常 2禁用 3成团人数已满 4已取消
     */
    ENABLE(1, "正常"),
    DISABLE(2, "禁用"),
    FULL(3, "成团人数已满"),
    CANCEL(4, "取消"),
    ;

    private final Integer code;
    private final String desc;

    TravelTimePeriodStatus(Integer code, String desc) {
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
