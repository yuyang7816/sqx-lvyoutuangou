package com.sqx.travel.user.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/7/16
 */
@Data
public class IndexDataVO {

    @Schema(description = "关注数量")
    private Long followNum;

    @Schema(description = "粉丝数量")
    private Long fansNum;

    @Schema(description = "收藏数量")
    private Long collectNum;

    @Schema(description = "优惠券数量")
    private Long couponNum;

    @Schema(description = "钱包余额")
    private BigDecimal amount;

    @Schema(description = "积分")
    private Integer points;

    @Schema(description = "动态数量")
    private Long talkNum;
}
