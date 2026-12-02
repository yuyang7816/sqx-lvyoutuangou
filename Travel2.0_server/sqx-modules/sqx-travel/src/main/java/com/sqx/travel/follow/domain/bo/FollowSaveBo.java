package com.sqx.travel.follow.domain.bo;

import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/8
 */
@Data
public class FollowSaveBo {

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 被关注用户id
     */
    private Long byUserId;
}
