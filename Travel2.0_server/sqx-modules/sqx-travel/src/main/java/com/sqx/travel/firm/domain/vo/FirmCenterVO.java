package com.sqx.travel.firm.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/7/14
 */
@Data
public class FirmCenterVO {

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "用户头像")
    private String avatar;

    @Schema(description = "可用发布次数")
    private Integer publishNum;

    @Schema(description = "团游参加人数")
    private Long tourNum;

    @Schema(description = "收益")
    private BigDecimal balance;

    @Schema(description = "动态数量")
    private Long talkNum;

    @Schema(description = "保证金余额")
    private BigDecimal deposit;
}
