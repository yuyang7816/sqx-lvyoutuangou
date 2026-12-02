package com.sqx.travel.order.domain.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.Size;
import java.util.List;

/**
 * @author chengming
 * @since 2025/12/19
 */
@Data
public class ShopCancelOrderBo {

    @ApiModelProperty(value = "订单ID列表")
    @Size(min = 1, message = "请选择订单")
    private List<Long> orderIds;

    private Long userId;
}
