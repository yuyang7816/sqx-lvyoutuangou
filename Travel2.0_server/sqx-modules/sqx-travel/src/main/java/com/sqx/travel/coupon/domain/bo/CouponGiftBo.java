package com.sqx.travel.coupon.domain.bo;

import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/13
 */
@Data
public class CouponGiftBo {

    /**
     * 优惠券Id
     */
    private Long couponId;

    /**
     * 用户Id
     */
    private Long userId;
}
