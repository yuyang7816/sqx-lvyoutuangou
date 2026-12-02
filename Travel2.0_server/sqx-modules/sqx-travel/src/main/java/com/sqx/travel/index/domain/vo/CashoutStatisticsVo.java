package com.sqx.travel.index.domain.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/9/30
 */
@Data
public class CashoutStatisticsVo {

    @ApiModelProperty(value = "总金额")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "总次数")
    private Long totalCount;

    @ApiModelProperty(value = "待转帐次数")
    private Long waitCount;
}
