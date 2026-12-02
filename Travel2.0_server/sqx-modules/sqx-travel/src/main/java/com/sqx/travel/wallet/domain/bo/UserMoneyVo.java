package com.sqx.travel.wallet.domain.bo;

import com.sqx.domain.repository.entity.app.UserMoney;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/12/19
 */
@Data
public class UserMoneyVo extends UserMoney {

    @Schema(description = "待结算金额")
    private BigDecimal waitSettleAmount;
}
