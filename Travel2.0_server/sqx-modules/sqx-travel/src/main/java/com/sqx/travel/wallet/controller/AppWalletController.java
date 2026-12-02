package com.sqx.travel.wallet.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.auth.app.annotation.Login;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.entity.travel.CashOutAccount;
import com.sqx.travel.wallet.domain.bo.*;
import com.sqx.travel.wallet.domain.vo.UserPointsDetailVo;
import com.sqx.travel.wallet.service.WalletService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author chengming
 * @since 2024/7/23
 */
@Api(value = "用户端-我的钱包", tags = {"用户端-我的钱包"})
@RestController
@RequestMapping("app/wallet")
public class AppWalletController {
    @Resource
    private WalletService walletService;

    @ApiOperation("获取钱包详情")
    @GetMapping("info")
    public Result info(Long userId) {
        return walletService.info(userId);
    }

    @ApiOperation("资金明细")
    @GetMapping("detail")
    public Result detail(Integer page, Integer limit, UserMoneyDetailsBo userMoneyDetailsBo) {
        return walletService.detail(page, limit, userMoneyDetailsBo);
    }

    @Login
    @ApiOperation("添加提现账号")
    @PostMapping("saveCashOutAccount")
    public Result saveCashOutAccount(@RequestAttribute Long userId, @RequestBody @Validated CashOutAccountSaveBo cashOutAccountSaveBo) {
        cashOutAccountSaveBo.setUserId(userId);
        return walletService.saveCashOutAccount(cashOutAccountSaveBo);
    }

    @Login
    @Operation(summary = "提现账号")
    @GetMapping("account")
    public Result<List<CashOutAccount>> account(@RequestAttribute @Parameter(hidden = true) Long userId) {
        List<CashOutAccount> accountList = walletService.account(userId);
        return Result.success(accountList);
    }

    @Login
    @Operation(summary = "修改提现账号")
    @PostMapping("updateCashOutAccount")
    public Result<Void> updateCashOutAccount(@RequestBody UpdateCashOutAccountBO updateCashOutAccountBO) {
        walletService.updateCashOutAccount(updateCashOutAccountBO);
        return Result.success();
    }

    @Login
    @Operation(summary = "删除提现账号")
    @PostMapping("deleteCashOutAccount")
    public Result<Void> deleteCashOutAccount(@RequestBody DeleteCashOutAccountBO deleteCashOutAccountBO) {
        walletService.deleteCashOutAccount(deleteCashOutAccountBO);
        return Result.success();
    }

    @ApiOperation("提现")
    @PostMapping("cashOut")
    public Result cashOut(@RequestBody @Validated CashOutBo cashOutBo) {
        return walletService.cashOut(cashOutBo);
    }

    @ApiOperation("收款码收款")
    @PostMapping("collectMoney")
    public Result collectMoney(@RequestBody @Validated CollectMoneyBo collectMoneyBo) {
        return walletService.collectMoney(collectMoneyBo);
    }

    @ApiOperation("二维码付款")
    @PostMapping("paymentQrCode")
    public Result paymentQrCode(@RequestBody @Validated PaymentQrCodeBo paymentQrCodeBo) {
        return walletService.paymentQrCode(paymentQrCodeBo);
    }

    @ApiOperation("提现记录")
    @GetMapping("cashOutRecord")
    public Result cashOutRecord(Integer page, Integer limit, Long userId) {
        return walletService.cashOutRecord(page, limit, userId);
    }

    @ApiOperation("充值")
    @PostMapping("topUp")
    public Result topUp(TopUpBo topUpBo) {
        return walletService.topUp(topUpBo);
    }

    @Operation(summary = "积分列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserPointsDetailVo.class)))
    @PostMapping("userPointsPage")
    public Result<IPage<UserPointsDetailVo>> userPointsPage(@RequestBody @Validated UserPointsDetailPageBo userPointsDetailPageBo) {
        IPage<UserPointsDetailVo> voIPage = walletService.userPointsPage(userPointsDetailPageBo);
        return Result.success(voIPage);
    }
}
