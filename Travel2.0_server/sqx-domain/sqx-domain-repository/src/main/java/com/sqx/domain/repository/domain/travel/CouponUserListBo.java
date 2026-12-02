package com.sqx.domain.repository.domain.travel;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/13
 */
@Data
public class CouponUserListBo {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "优惠券名称")
    private String couponName;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "优惠券状态 0正常  1已使用  2已失效")
    private Integer status;
}
