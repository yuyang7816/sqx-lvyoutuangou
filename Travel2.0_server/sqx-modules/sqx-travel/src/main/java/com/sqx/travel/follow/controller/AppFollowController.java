package com.sqx.travel.follow.controller;

import com.sqx.auth.app.annotation.Login;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.follow.domain.bo.FollowSaveBo;
import com.sqx.travel.follow.service.FollowService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/8
 */
@Api(value = "用户端-关注", tags = {"用户端-关注"})
@RequestMapping("/app/follow/")
@RestController
public class AppFollowController {
    @Resource
    private FollowService followService;

    @Login
    @ApiOperation("关注用户")
    @PostMapping("save")
    public Result save(@RequestAttribute Long userId, @RequestBody FollowSaveBo followSaveBo) {
        followSaveBo.setUserId(userId);
        return followService.save(followSaveBo);
    }

    @Login
    @ApiOperation("我的关注")
    @GetMapping("followList")
    public Result followList(@RequestAttribute Long userId, Integer page, Integer limit) {
        return followService.followList(userId, page, limit);
    }

    @Login
    @ApiOperation("我的粉丝")
    @GetMapping("fansList")
    public Result fansList(@RequestAttribute Long userId, Integer page, Integer limit) {
        return followService.fansList(userId, page, limit);
    }
}
