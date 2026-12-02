package com.sqx.travel.wallet.domain.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/7/30
 */
@Data
public class CashOutAccountSaveBo {

    /**
     * 账户类型 1支付宝 2微信
     */
    @ApiModelProperty(value = "账户类型 1支付宝 2微信")
    private Integer type;

    /**
     * 账户账号
     */
    @ApiModelProperty(value = "account_number")
    private String accountNumber;

    /**
     * 账户名称
     */
    @ApiModelProperty(value = "account_name")
    private String accountName;

    private Long userId;
}
