package com.sqx.travel.user.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.ApplyInfoVo;
import com.sqx.domain.repository.domain.travel.ApplysBo;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.travel.user.domain.bo.*;
import com.sqx.travel.user.domain.vo.UserVO;
import com.sqx.travel.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/4/24
 */
@Tag(name = "管理端-用户", description = "管理端-用户")
@RestController
@RequestMapping("/admin/user")
public class AdminUserController {

    @Autowired
    private UserService userService;

    @Operation(summary = "用户列表")
    @PostMapping("list")
    public Result<Page<UserEntity>> list(@RequestBody @Validated ListUserBO listUserBO) {
        Page<UserEntity> userEntityList = userService.list(listUserBO);
        return Result.success(userEntityList);
    }

    @Operation(summary = "用户信息")
    @GetMapping("info")
    public Result<UserVO> info(@NotNull(message = "用户id不能为空") Long userId) {
        return userService.info(null, userId);
    }

    @Operation(summary = "修改用户信息")
    @PostMapping("update")
    public Result<Page<UserEntity>> update(@RequestBody @Validated UpdateUserBO updateUserBO) {
        userService.update(updateUserBO);
        return Result.success();
    }

    @Operation(summary = "删除用户信息")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated DeleteUserBO deleteUserBO) {
        userService.delete(deleteUserBO);
        return Result.success();
    }

    @Operation(summary = "我的报名列表")
    @PostMapping("applys")
    public Result<IPage<ApplyInfoVo>> applys(@RequestBody @Validated ApplysBo applysBo) {
        IPage<ApplyInfoVo> voIPage = userService.applys(applysBo);
        return Result.success(voIPage);
    }

    @Operation(summary = "修改发布次数")
    @PostMapping("updatePublishNum")
    public Result<Void> updatePublishNum(@RequestBody @Validated UpdatePublishNumBo updatePublishNumBo) {
        userService.updatePublishNum(updatePublishNumBo);
        return Result.success();
    }

    @Operation(summary = "退保证金")
    @PostMapping("refundDeposit")
    public Result<Void> refundDeposit(@RequestBody @Validated RefundDepositBo refundDepositBo) {
        userService.refundDeposit(refundDepositBo);
        return Result.success();
    }

    @Operation(summary = "修改用户会员")
    @PostMapping("updateVip")
    public Result<Void> updateVip(@RequestBody @Validated UpdateVipBo updateVipBo) {
        userService.updateVip(updateVipBo);
        return Result.success();
    }
}
