package com.sqx.travel.wallet.domain.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2024/7/30
 */
@Data
public class CashOutBo {

    @ApiModelProperty("提现金额")
    private BigDecimal amount;

    @ApiModelProperty("提现账户类型 1支付宝 2微信")
    private Integer type;

    @ApiModelProperty("提现账户")
    private String accountNumber;

    @ApiModelProperty("用户id")
    private Long userId;
}
