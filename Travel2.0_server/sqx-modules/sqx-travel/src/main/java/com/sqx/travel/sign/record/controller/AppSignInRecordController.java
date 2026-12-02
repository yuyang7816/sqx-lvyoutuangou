package com.sqx.travel.sign.record.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.auth.app.annotation.Login;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.sign.record.domain.bo.SignInBo;
import com.sqx.travel.sign.record.domain.bo.SignInRecordInfoBo;
import com.sqx.travel.sign.record.domain.bo.SignInRecordPageBo;
import com.sqx.travel.sign.record.domain.vo.CheckInTodayVo;
import com.sqx.travel.sign.record.domain.vo.SignInRecordVo;
import com.sqx.travel.sign.record.service.SignInRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 签到记录 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:57:09
 */
@Tag(name = "用户端-签到记录", description = "用户端-签到记录")
@RestController
@RequestMapping("/app/signInRecord")
public class AppSignInRecordController {

    @Resource
    private SignInRecordService signInRecordService;

    /**
     * 签到
     */
    @Login
    @Operation(summary = "签到")
    @PostMapping("sign")
    public Result<Void> sign(@RequestAttribute Long userId, @RequestBody @Validated SignInBo signInBo) {
        signInBo.setUserId(userId);
        signInRecordService.sign(signInBo);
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

    @Login
    @Operation(summary = "今日是否签到")
    @GetMapping("checkInToday")
    public Result<CheckInTodayVo> checkInToday(@RequestAttribute("userId") Long userId) {
        CheckInTodayVo vo = signInRecordService.checkInToday(userId);
        return Result.success(vo);
    }
}
