package com.sqx.travel.deposit.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.deposit.domain.bo.DepositTransactionInfoBo;
import com.sqx.travel.deposit.domain.bo.DepositTransactionPageBo;
import com.sqx.travel.deposit.domain.bo.DepositTransactionSaveBo;
import com.sqx.travel.deposit.domain.bo.DepositTransactionUpdateBo;
import com.sqx.travel.deposit.domain.vo.DepositTransactionVo;
import com.sqx.travel.deposit.service.DepositTransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 保证金交易明细 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-19 10:37:52
 */
@Tag(name = "管理端-保证金交易明细", description = "管理端-保证金交易明细")
@RestController
@RequestMapping("/admin/depositTransaction")
public class AdminDepositTransactionController {

    @Resource
    private DepositTransactionService depositTransactionService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated DepositTransactionSaveBo depositTransactionSaveBo) {
        depositTransactionService.saveInfo(depositTransactionSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = DepositTransactionVo.class)))
    @PostMapping("page")
    public Result<IPage<DepositTransactionVo>> page(@RequestBody @Validated DepositTransactionPageBo depositTransactionPageBo) {
        IPage<DepositTransactionVo> voIPage = depositTransactionService.pageInfo(depositTransactionPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = DepositTransactionVo.class)))
    @PostMapping("info")
    public Result<DepositTransactionVo> info(@RequestBody @Validated DepositTransactionInfoBo depositTransactionInfoBo) {
        DepositTransactionVo vo = depositTransactionService.info(depositTransactionInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated DepositTransactionUpdateBo depositTransactionUpdateBo) {
        depositTransactionService.updateInfo(depositTransactionUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated DepositTransactionInfoBo depositTransactionInfoBo) {
        depositTransactionService.delete(depositTransactionInfoBo);
        return Result.success();
    }
}
