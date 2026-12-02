package com.sqx.travel.user.controller;


import com.sqx.auth.app.annotation.Login;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.travel.user.domain.bo.ForgetPasswordBO;
import com.sqx.travel.user.domain.bo.RefundDepositBo;
import com.sqx.travel.user.domain.bo.UpdateUserBO;
import com.sqx.travel.user.domain.vo.HomePageVO;
import com.sqx.travel.user.domain.vo.IndexDataVO;
import com.sqx.travel.user.domain.vo.UserVO;
import com.sqx.travel.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;

/**
 * @author chengming
 * @since 2025/4/24
 */
@Tag(name = "用户端-用户", description = "用户端-用户")
@RestController
@RequestMapping("/app/user")
public class AppUserController {

    @Autowired
    private UserService userService;

    @Operation(summary = "获取当前登录用户信息")
    @Login
    @GetMapping("info")
    public Result<UserVO> info(@RequestAttribute("userId") Long userId) {
        return userService.info(userId, null);
    }

    @Operation(summary = "根据id获取用户信息")
    @Login
    @GetMapping("getUserInfoById")
    public Result<UserVO> getUserInfoById(@RequestAttribute("userId") Long currUserId, Long userId) {
        return userService.info(currUserId, userId);
    }

    @Operation(summary = "根据手机号获取用户信息")
    @Login
    @GetMapping("getUserInfoByPhone")
    public Result<UserEntity> getUserInfoByPhone(@NotBlank(message = "手机号不能为空") String phone) {
        return userService.getUserInfoByPhone(phone);
    }

    @Operation(summary = "根据用户Id/手机号获取用户信息")
    @Login
    @GetMapping("findUser")
    public Result<UserEntity> findUser(String param) {
        return userService.findUser(param);
    }

    @Operation(summary = "忘记密码")
    @PostMapping("forgetPassword")
    public Result<Void> forgetPassword(@RequestBody ForgetPasswordBO forgetPasswordBO) {
        return userService.forgetPassword(forgetPasswordBO);
    }

    @Operation(summary = "修改用户信息")
    @Login
    @PostMapping("update")
    public Result<UserEntity> update(@RequestBody @Validated UpdateUserBO updateUserBO) {
        userService.update(updateUserBO);
        return Result.success();
    }

    @Operation(summary = "用户个人中心数据统计")
    @Login
    @GetMapping("indexData")
    public Result<IndexDataVO> indexData(@RequestAttribute("userId") Long userId) {
        IndexDataVO vo = userService.indexData(userId);
        return Result.success(vo);
    }

    @Operation(summary = "用户个人主页")
    @GetMapping("homepage")
    public Result<HomePageVO> homepage(Long userId) {
        HomePageVO vo = userService.homepage(userId);
        return Result.success(vo);
    }

    @Operation(summary = "退保证金")
    @PostMapping("refundDeposit")
    public Result<Void> refundDeposit(@RequestBody @Validated RefundDepositBo refundDepositBo) {
        userService.refundDeposit(refundDepositBo);
        return Result.success();
    }
}
