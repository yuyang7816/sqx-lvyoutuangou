package com.sqx.travel.coupon.service;

import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.CouponUserListBo;

/**
 * @author chengming
 * @since 2024/8/13
 */
public interface CouponUserService {
    Result list(Integer page, Integer limit, CouponUserListBo couponUserListBo);

    Result getCoupon(Long userId, Long couponId);
}
