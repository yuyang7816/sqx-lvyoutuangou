package com.sqx.travel.order.domain.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2024/8/8
 */
@Data
public class OrderPayBo {
    @ApiModelProperty("用户id")
    @NotNull(message = "用户id不能为空")
    private Long userId;

    @ApiModelProperty("订单id")
    @NotNull(message = "请选择订单")
    private Long orderId;

    @ApiModelProperty("支付方式（1app微信 2微信公众号 3微信小程序 4app支付宝 5H5支付宝 6零钱）")
    @NotNull(message = "请选择支付渠道")
    private Integer payWay;
}
