package com.sqx.travel.coupon.controller;

import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.CouponUserListBo;
import com.sqx.travel.coupon.service.CouponUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/13
 */
@Api(value = "管理端-用户优惠券", tags = {"管理端-用户优惠券"})
@RequestMapping("/admin/couponUser/")
@RestController
public class AdminCouponUserController {
    @Resource
    private CouponUserService couponUserService;

    @ApiOperation("用户优惠券列表")
    @GetMapping("list")
    public Result list(Integer page, Integer limit, CouponUserListBo couponUserListBo){
        return couponUserService.list(page, limit, couponUserListBo);
    }
}
