package com.sqx.travel.wallet.domain.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2024/8/2
 */
@Data
public class CollectMoneyBo {

    @ApiModelProperty("用户id")
    @NotNull(message = "用户id不能为空")
    private Long userId;

    @ApiModelProperty("金额")
    @Min(value = 0, message = "金额不能小于0")
    private BigDecimal amount;
}
