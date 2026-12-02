package com.sqx.travel.coupon.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.auth.app.annotation.Login;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.CouponListBo;
import com.sqx.domain.repository.domain.travel.CouponVo;
import com.sqx.travel.coupon.service.CouponService;
import io.swagger.annotations.Api;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/13
 */
@Api(value = "用户端-优惠券", tags = {"用户端-优惠券"})
@RequestMapping("/app/coupon/")
@RestController
public class AppCouponController {

    @Resource
    private CouponService couponService;

    @Login
    @Operation(summary = "优惠券列表")
    @PostMapping("couponList")
    public Result<IPage<CouponVo>> couponList(@RequestAttribute Long userId, @RequestBody CouponListBo couponListBo) {
        couponListBo.setUserId(userId);
        IPage<CouponVo> voIPage = couponService.couponList(couponListBo);
        return Result.success(voIPage);
    }
}
