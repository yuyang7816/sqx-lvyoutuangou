package com.sqx.travel.talk.enums;

/**
 * @author chengming
 * @since 2024/8/7
 */
public enum TalkStatus {
    /**
     * 状态 1待审核 2已发布 3已下架
     */
    WAIT(1, "待审核"),
    HAS_PUBLISHED(2, "已发布"),
    DISABLE(3, "已下架")
    ;

    private final Integer code;
    private final String desc;

    TalkStatus(Integer code, String desc) {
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
