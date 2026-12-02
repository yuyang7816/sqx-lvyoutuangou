package com.sqx.domain.repository.domain.travel;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/13
 */
@Data
public class CouponListBo extends PageParam {

    /**
     * 优惠券名称
     */
    @Schema(description = "优惠券名称")
    private String couponName;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "优惠券类型 0全部可用 1活动优惠券")
    private Integer couponType;
}
