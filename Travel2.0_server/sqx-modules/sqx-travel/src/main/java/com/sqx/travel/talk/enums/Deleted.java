package com.sqx.travel.talk.enums;

/**
 * @author chengming
 * @since 2024/8/7
 */
public enum Deleted {
    /**
     * 是否删除 0未删除 1已删除
     */
    NOT_DELETE(0, "未删除"),
    DELETED(1, "已删除"),
    ;

    private final Integer code;
    private final String desc;

    Deleted(Integer code, String desc) {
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
