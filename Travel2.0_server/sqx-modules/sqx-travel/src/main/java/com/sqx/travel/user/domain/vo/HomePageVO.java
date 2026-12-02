package com.sqx.travel.user.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/11/25
 */
@Data
public class HomePageVO {

    @Schema(description = "关注")
    private Long follows;

    @Schema(description = "粉丝")
    private Long fans;

    @Schema(description = "获赞")
    private Long likes;
}
