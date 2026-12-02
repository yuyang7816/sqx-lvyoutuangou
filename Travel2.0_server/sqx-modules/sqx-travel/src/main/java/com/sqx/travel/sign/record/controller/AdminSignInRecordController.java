package com.sqx.travel.sign.record.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.sign.record.domain.bo.SignInRecordInfoBo;
import com.sqx.travel.sign.record.domain.bo.SignInRecordPageBo;
import com.sqx.travel.sign.record.domain.bo.SignInRecordSaveBo;
import com.sqx.travel.sign.record.domain.bo.SignInRecordUpdateBo;
import com.sqx.travel.sign.record.domain.vo.SignInRecordVo;
import com.sqx.travel.sign.record.service.SignInRecordService;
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
 * 签到记录 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:57:09
 */
@Tag(name = "管理端-签到记录", description = "管理端-签到记录")
@RestController
@RequestMapping("/admin/signInRecord")
public class AdminSignInRecordController {

    @Resource
    private SignInRecordService signInRecordService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated SignInRecordSaveBo signInRecordSaveBo) {
        signInRecordService.saveInfo(signInRecordSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = SignInRecordVo.class)))
    @PostMapping("page")
    public Result<IPage<SignInRecordVo>> page(@RequestBody @Validated SignInRecordPageBo signInRecordPageBo) {
        IPage<SignInRecordVo> voIPage = signInRecordService.pageInfo(signInRecordPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = SignInRecordVo.class)))
    @PostMapping("info")
    public Result<SignInRecordVo> info(@RequestBody @Validated SignInRecordInfoBo signInRecordInfoBo) {
        SignInRecordVo vo = signInRecordService.info(signInRecordInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated SignInRecordUpdateBo signInRecordUpdateBo) {
        signInRecordService.updateInfo(signInRecordUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated SignInRecordInfoBo signInRecordInfoBo) {
        signInRecordService.delete(signInRecordInfoBo);
        return Result.success();
    }
}
