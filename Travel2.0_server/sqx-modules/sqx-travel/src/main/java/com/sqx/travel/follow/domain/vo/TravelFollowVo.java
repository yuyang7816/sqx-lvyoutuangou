package com.sqx.travel.follow.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/8/8
 */
@Data
public class TravelFollowVo {

    /**
     * id
     */
    private Long id;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 用户名
     */
    private String userName;

    /**
     * 头像
     */
    private String userAvatar;

    /**
     * 被关注用户id
     */
    private Long byUserId;

    /**
     * 被关注用户名
     */
    private String byUserName;

    /**
     * 被关注用户头像
     */
    private String byUserAvatar;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 是否关注
     */
    private boolean follow;
}
