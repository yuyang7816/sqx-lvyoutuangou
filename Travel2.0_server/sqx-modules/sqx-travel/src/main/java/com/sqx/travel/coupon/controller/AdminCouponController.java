package com.sqx.travel.coupon.controller;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.coupon.domain.bo.CouponGiftBo;
import com.sqx.domain.repository.domain.travel.CouponListBo;
import com.sqx.travel.coupon.domain.bo.CouponSaveBo;
import com.sqx.travel.coupon.domain.bo.CouponUpdateBo;
import com.sqx.travel.coupon.service.CouponService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/13
 */
@Api(value = "管理端-优惠券", tags = {"管理端-优惠券"})
@RequestMapping("/admin/coupon/")
@RestController
public class AdminCouponController {
    @Resource
    private CouponService couponService;

    @ApiOperation("添加优惠券")
    @PostMapping("save")
    public Result save(@RequestBody @Validated CouponSaveBo couponSaveBo) {
        return couponService.save(couponSaveBo);
    }

    @ApiOperation("优惠券列表")
    @GetMapping("page")
    public Result page(Integer page, Integer limit, CouponListBo couponListBo) {
        return couponService.page(page, limit, couponListBo);
    }

    @ApiOperation("详情")
    @GetMapping("info")
    public Result info(Long id) {
        return couponService.info(id);
    }

    @ApiOperation("修改")
    @PostMapping("update")
    public Result update(@RequestBody @Validated CouponUpdateBo couponUpdateBo) {
        return couponService.update(couponUpdateBo);
    }

    @ApiOperation("删除")
    @GetMapping("delete")
    public Result delete(Long id) {
        return couponService.delete(id);
    }

    @ApiOperation("赠送优惠券")
    @PostMapping("gift")
    public Result gift(@RequestBody CouponGiftBo couponGiftBo) {
        return couponService.gift(couponGiftBo);
    }
}
