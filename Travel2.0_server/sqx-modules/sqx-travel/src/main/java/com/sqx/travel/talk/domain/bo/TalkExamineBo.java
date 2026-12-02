package com.sqx.travel.talk.domain.bo;

import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/8
 */
@Data
public class TalkExamineBo {

    /**
     * 动态id
     */
    private Long id;

    /**
     * 状态 1待审核 2已发布 3已下架 4审核不通过
     */
    private Integer status;

    /**
     * 拒绝理由
     */
    private String reason;
}

