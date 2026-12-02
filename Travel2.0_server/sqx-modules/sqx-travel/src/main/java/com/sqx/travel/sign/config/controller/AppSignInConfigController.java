package com.sqx.travel.sign.config.controller;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.sign.config.domain.vo.SignInConfigVo;
import com.sqx.travel.sign.config.service.SignInConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * 签到配置 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:55:57
 */
@Tag(name = "用户端-签到配置", description = "用户端-签到配置")
@RestController
@RequestMapping("/app/signInConfig")
public class AppSignInConfigController {

    @Resource
    private SignInConfigService signInConfigService;

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = SignInConfigVo.class)))
    @GetMapping("list")
    public Result<List<SignInConfigVo>> list() {
        List<SignInConfigVo> voList = signInConfigService.listInfo();
        return Result.success(voList);
    }
}
