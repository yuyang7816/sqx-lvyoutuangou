package com.sqx.travel.publication.record.enums;

/**
 * @author chengming
 * @since 2025/8/18
 */
public enum PublicationDirectionEnum {
    /**
     * 发布次数流向 1=增加 2=减少
     */
    INCR(1, "增加"),
    DECR(2, "减少"),
    ;

    private final Integer code;
    private final String desc;

    PublicationDirectionEnum(Integer code, String desc) {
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
