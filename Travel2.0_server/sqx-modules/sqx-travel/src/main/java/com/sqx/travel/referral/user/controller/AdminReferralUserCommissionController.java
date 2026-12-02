package com.sqx.travel.referral.user.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.travel.referral.commission.domain.vo.ReferralListVo;
import com.sqx.travel.referral.user.domain.bo.ReferralUserCommissionUpdateBo;
import com.sqx.travel.referral.user.domain.vo.ReferralUserCommissionVo;
import com.sqx.travel.referral.user.service.ReferralUserCommissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 用户佣金 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-04 14:44:53
 */
@Tag(name = "管理端-用户佣金", description = "管理端-用户佣金")
@RestController
@RequestMapping("/admin/referral/userCommission")
public class AdminReferralUserCommissionController {

    @Resource
    private ReferralUserCommissionService referralUserCommissionService;

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @PostMapping("info")
    public Result<ReferralUserCommissionVo> info(Long userId) {
        ReferralUserCommissionVo vo = referralUserCommissionService.info(userId);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated ReferralUserCommissionUpdateBo referralUserCommissionUpdateBo) {
        referralUserCommissionService.updateInfo(referralUserCommissionUpdateBo);
        return Result.success();
    }

    @Operation(summary = "邀请用户列表")
    @GetMapping("referralUserList")
    public Result<IPage<UserEntity>> referralUserList(Long userId) {
        IPage<UserEntity> userList = referralUserCommissionService.referralUserList(userId);
        return Result.success(userList);
    }

    @Operation(summary = "收益奖励列表")
    @GetMapping("referralList")
    public Result<IPage<ReferralListVo>> referralList(Long userId) {
        IPage<ReferralListVo> voIPage = referralUserCommissionService.referralList(userId);
        return Result.success(voIPage);
    }
}
