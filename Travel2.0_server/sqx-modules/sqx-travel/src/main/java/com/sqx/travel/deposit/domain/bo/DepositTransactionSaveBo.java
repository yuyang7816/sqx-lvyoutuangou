package com.sqx.travel.deposit.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-19 10:37:52
 */
@Data
public class DepositTransactionSaveBo {

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "金额")
    private BigDecimal amount;

    @Schema(description = "流向: 1=收入, 2=支出")
    private Boolean direction;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "描述")
    private String description;
}
