package com.sqx.travel.talk.enums;

/**
 * @author chengming
 * @since 2024/8/7
 */
public enum RecommendEnum {
    /**
     * 是否推荐 1推荐 2不推荐
     */
    YES(1, "推荐"),
    NO(2, "不推荐"),
    ;

    private final Integer code;
    private final String desc;

    RecommendEnum(Integer code, String desc) {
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
