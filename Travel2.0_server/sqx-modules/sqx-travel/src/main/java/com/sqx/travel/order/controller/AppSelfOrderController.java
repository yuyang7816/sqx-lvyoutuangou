package com.sqx.travel.order.controller;

import com.sqx.auth.app.annotation.Login;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.order.domain.bo.*;
import com.sqx.travel.order.service.SelfOrderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Api(value = "用户端-订单", tags = {"用户端-订单"})
@RequestMapping("/app/order/")
@RestController
public class AppSelfOrderController {
    @Resource
    private SelfOrderService selfOrderService;

    @Login
    @PostMapping("save")
    @ApiOperation("保存订单")
    public Result save(@RequestAttribute Long userId, @RequestBody SelfOrderSaveBo selfOrderSaveBo) {
        selfOrderSaveBo.setUserId(userId);
        return selfOrderService.save(selfOrderSaveBo);
    }

    @Login
    @ApiOperation("修改订单")
    @PostMapping("update")
    public Result update(@RequestBody SelfOrderUpdateBo selfOrderUpdateBo) {
        return selfOrderService.update(selfOrderUpdateBo);
    }

    @Login
    @GetMapping("page")
    @ApiOperation("我的订单列表")
    public Result page(Integer page, Integer limit,
                       @RequestAttribute Long userId,
                       @ApiParam("订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价）") @RequestParam(required = false) Integer status) {
        return selfOrderService.page(page, limit, userId, status);
    }

    @Login
    @GetMapping("info")
    @ApiOperation("订单详情")
    public Result info(@RequestAttribute Long userId, Long orderId) {
        return selfOrderService.info(userId, orderId);
    }

    @Login
    @ApiOperation("用户取消订单")
    @GetMapping("cancel")
    public Result cancel(@ApiParam("订单id") @RequestParam Long orderId) {
        return selfOrderService.cancel(orderId);
    }

    @Login
    @ApiOperation("商家取消订单")
    @PostMapping("shopCancel")
    public Result shopCancel(@RequestAttribute("userId") Long userId, @RequestBody ShopCancelOrderBo shopCancelOrderBo) {
        shopCancelOrderBo.setUserId(userId);
        return selfOrderService.shopCancel(shopCancelOrderBo);
    }

    @Login
    @ApiOperation("零钱支付")
    @GetMapping("changePay")
    public Result changePay(Long orderId){
        return selfOrderService.changePay(orderId);
    }

    @Login
    @ApiOperation("检测是否完成支付")
    @GetMapping("checkPay")
    public Result wxPayWeb(Long orderId){
        return selfOrderService.checkPay(orderId);
    }

    @Login
    @ApiOperation("拉起支付")
    @PostMapping("pay")
    public Result pay(@RequestBody OrderPayBo orderPayBo){
        return selfOrderService.pay(orderPayBo);
    }

    @Login
    @ApiOperation("核销订单")
    @PostMapping("verify")
    public Result verify(@RequestBody OrderVerifyBo orderVerifyBo){
        return selfOrderService.verify(orderVerifyBo);
    }
}
