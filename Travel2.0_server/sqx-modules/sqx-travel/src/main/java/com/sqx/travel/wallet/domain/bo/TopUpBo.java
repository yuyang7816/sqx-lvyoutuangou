package com.sqx.travel.wallet.domain.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2024/8/2
 */
@Data
public class TopUpBo {

    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("金额")
    private BigDecimal amount;
}
