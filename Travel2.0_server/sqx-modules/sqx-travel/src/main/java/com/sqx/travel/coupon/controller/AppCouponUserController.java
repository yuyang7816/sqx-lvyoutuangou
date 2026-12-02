package com.sqx.travel.coupon.controller;

import com.sqx.auth.app.annotation.Login;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.CouponUserListBo;
import com.sqx.travel.coupon.service.CouponUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/13
 */
@Api(value = "用户端-优惠券", tags = {"用户端-优惠券"})
@RequestMapping("/app/couponUser/")
@RestController
public class AppCouponUserController {
    @Resource
    private CouponUserService couponUserService;

    @Login
    @ApiOperation("用户优惠券列表")
    @GetMapping("list")
    public Result list(@RequestAttribute Long userId, Integer page, Integer limit, CouponUserListBo couponUserListBo){
        couponUserListBo.setUserId(userId);
        return couponUserService.list(page, limit, couponUserListBo);
    }

    @Login
    @ApiOperation("领取优惠券")
    @GetMapping("getCoupon")
    public Result getCoupon(@RequestAttribute Long userId, Long couponId) {
        return couponUserService.getCoupon(userId, couponId);
    }
}
