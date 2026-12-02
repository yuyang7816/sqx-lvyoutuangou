package com.sqx.travel.wallet.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Min;
import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/12/8
 */
@Data
public class UpdateUserMoneyBo {

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "金额")
    @Min(value = 0, message = "金额不能小于0")
    private BigDecimal money;

    @Schema(description = "操作 incr=增加 decr=减少")
    private String opt;
}
