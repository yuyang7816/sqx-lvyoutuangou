package com.sqx.travel.wallet.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/7/14
 */
@Data
public class UpdateCashOutAccountBO {

    @Schema(description = "账户id")
    private Long cashOutId;

    @Schema(description = "账户账号")
    private String accountNumber;

    @Schema(description = "账户名称")
    private String accountName;
}
