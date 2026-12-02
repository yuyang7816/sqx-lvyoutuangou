package com.sqx.domain.repository.domain.travel;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/8/13
 */
@Data
public class TalkLikePageBo {

    @Schema(description = "当前登录人用户id")
    private Long userId;

    @Schema(description = "目标用户id")
    private Long targetUserId;
}
