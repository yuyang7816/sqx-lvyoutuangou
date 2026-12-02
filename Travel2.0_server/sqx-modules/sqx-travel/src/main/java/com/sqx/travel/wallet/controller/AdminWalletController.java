package com.sqx.travel.wallet.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.PagePayBo;
import com.sqx.travel.wallet.domain.bo.UpdateUserMoneyBo;
import com.sqx.travel.wallet.domain.bo.UserMoneyDetailsBo;
import com.sqx.travel.wallet.domain.bo.UserPointsDetailPageBo;
import com.sqx.travel.wallet.domain.vo.UserPointsDetailVo;
import com.sqx.travel.wallet.service.WalletService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/1
 */
@Api(value = "管理端-钱包", tags = {"管理端-钱包"})
@RestController
@RequestMapping("admin/wallet")
public class AdminWalletController {
    @Resource
    private WalletService walletService;

    @ApiOperation("管理平台确认提现")
    @GetMapping(value = "/confirmCashOut")
    public Result confirmCashOut(Long cashOutId, Integer status, String reason) {
        return walletService.confirmCashOut(cashOutId, status, reason);
    }

    @ApiOperation("提现记录")
    @GetMapping("cashOutList")
    public Result cashOutList(Integer page, Integer limit, String userName, String phone, Integer status, Long userId, String startTime, String endTime, Integer classify) {
        return walletService.cashOutList(page, limit, userName, phone, status, userId, startTime, endTime, classify);
    }

    @ApiOperation("资金明细")
    @GetMapping("detail")
    public Result detail(Integer page, Integer limit, UserMoneyDetailsBo userMoneyDetailsBo) {
        return walletService.detail(page, limit, userMoneyDetailsBo);
    }

    @ApiOperation("支付明细")
    @PostMapping("pagePay")
    public Result pagePay(Integer page, Integer limit, @RequestBody PagePayBo pagePayBo) {
        return walletService.pagePay(page, limit, pagePayBo);
    }

    @Operation(summary = "积分列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserPointsDetailVo.class)))
    @PostMapping("userPointsPage")
    public Result<IPage<UserPointsDetailVo>> userPointsPage(@RequestBody @Validated UserPointsDetailPageBo userPointsDetailPageBo) {
        IPage<UserPointsDetailVo> voIPage = walletService.userPointsPage(userPointsDetailPageBo);
        return Result.success(voIPage);
    }

    @Operation(summary = "修改用户余额")
    @PostMapping("updateUserMoney")
    public Result updateUserMoney(@RequestBody @Validated UpdateUserMoneyBo updateUserMoneyBo) {
        walletService.updateUserMoney(updateUserMoneyBo);
        return Result.success();
    }
}
