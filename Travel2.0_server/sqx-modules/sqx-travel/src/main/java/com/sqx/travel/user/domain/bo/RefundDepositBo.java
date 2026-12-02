package com.sqx.travel.user.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.Min;
import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/12/19
 */
@Data
public class RefundDepositBo {

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "金额")
    @Min(value = 0, message = "金额不能小于0")
    private BigDecimal amount;
}
