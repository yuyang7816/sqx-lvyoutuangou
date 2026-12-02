package com.sqx.travel.sign.config.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.sign.config.domain.bo.SignInConfigInfoBo;
import com.sqx.travel.sign.config.domain.bo.SignInConfigPageBo;
import com.sqx.travel.sign.config.domain.bo.SignInConfigSaveBo;
import com.sqx.travel.sign.config.domain.bo.SignInConfigUpdateBo;
import com.sqx.travel.sign.config.domain.vo.SignInConfigVo;
import com.sqx.travel.sign.config.service.SignInConfigService;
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
 * 签到配置 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:55:57
 */
@Tag(name = "管理端-签到配置", description = "管理端-签到配置")
@RestController
@RequestMapping("/admin/signInConfig")
public class AdminSignInConfigController {

    @Resource
    private SignInConfigService signInConfigService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated SignInConfigSaveBo signInConfigSaveBo) {
        signInConfigService.saveInfo(signInConfigSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = SignInConfigVo.class)))
    @PostMapping("page")
    public Result<IPage<SignInConfigVo>> page(@RequestBody @Validated SignInConfigPageBo signInConfigPageBo) {
        IPage<SignInConfigVo> voIPage = signInConfigService.pageInfo(signInConfigPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = SignInConfigVo.class)))
    @PostMapping("info")
    public Result<SignInConfigVo> info(@RequestBody @Validated SignInConfigInfoBo signInConfigInfoBo) {
        SignInConfigVo vo = signInConfigService.info(signInConfigInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated SignInConfigUpdateBo signInConfigUpdateBo) {
        signInConfigService.updateInfo(signInConfigUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated SignInConfigInfoBo signInConfigInfoBo) {
        signInConfigService.delete(signInConfigInfoBo);
        return Result.success();
    }
}
