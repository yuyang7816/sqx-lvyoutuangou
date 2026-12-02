package com.sqx.travel.talk.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/8/13
 */
@Data
public class TalkFollowPageBo {

    @Schema(description = "当前登录人用户id")
    private Long userId;
}
