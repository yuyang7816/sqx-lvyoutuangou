package com.sqx.travel.coupon.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.coupon.domain.bo.CouponGiftBo;
import com.sqx.domain.repository.domain.travel.CouponListBo;
import com.sqx.travel.coupon.domain.bo.CouponSaveBo;
import com.sqx.travel.coupon.domain.bo.CouponUpdateBo;
import com.sqx.domain.repository.domain.travel.CouponVo;

/**
 * @author chengming
 * @since 2024/8/13
 */
public interface CouponService {
    Result save(CouponSaveBo couponSaveBo);

    Result page(Integer page, Integer limit, CouponListBo couponListBo);

    Result info(Long id);

    Result update(CouponUpdateBo couponUpdateBo);

    Result delete(Long id);

    Result gift(CouponGiftBo couponGiftBo);

    IPage<CouponVo> couponList(CouponListBo couponListBo);
}
