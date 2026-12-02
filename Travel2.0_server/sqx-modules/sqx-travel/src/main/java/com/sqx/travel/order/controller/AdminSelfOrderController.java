package com.sqx.travel.order.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.OrderAdminPageBo;
import com.sqx.travel.order.domain.bo.OrderVerifyBo;
import com.sqx.travel.order.domain.bo.SelfOrderUpdateBo;
import com.sqx.domain.repository.domain.travel.OrderAdminPageVo;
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
@Api(value = "管理端-订单", tags = {"管理端-订单"})
@RequestMapping("/admin/order/")
@RestController
public class AdminSelfOrderController {
    @Resource
    private SelfOrderService selfOrderService;

    @ApiOperation("修改订单")
    @PostMapping("update")
    public Result update(@RequestBody SelfOrderUpdateBo selfOrderUpdateBo) {
        return selfOrderService.update(selfOrderUpdateBo);
    }

    @GetMapping("page")
    @ApiOperation("我的订单列表")
    public Result page(Integer page, Integer limit,
                       Long userId,
                       @ApiParam("订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价）") @RequestParam(required = false) Integer status) {
        return selfOrderService.page(page, limit, userId, status);
    }

    @GetMapping("info")
    @ApiOperation("订单详情")
    public Result info(Long userId, Long orderId) {
        return selfOrderService.info(userId, orderId);
    }

    @ApiOperation("取消订单")
    @GetMapping("cancel")
    public Result cancel(@ApiParam("订单id") Long orderId) {
        return selfOrderService.cancel(orderId);
    }

    @ApiOperation("检测是否完成支付")
    @GetMapping("checkPay")
    public Result wxPayWeb(Long orderId){
        return selfOrderService.checkPay(orderId);
    }

    @ApiOperation("核销订单")
    @PostMapping("verify")
    public Result verify(@RequestBody OrderVerifyBo orderVerifyBo){
        return selfOrderService.verify(orderVerifyBo);
    }

    @PostMapping("adminPage")
    @ApiOperation("管理端订单列表")
    public Result<IPage<OrderAdminPageVo>> adminPage(@RequestBody OrderAdminPageBo orderAdminPageBo) {
        return selfOrderService.adminPage(orderAdminPageBo);
    }
}
