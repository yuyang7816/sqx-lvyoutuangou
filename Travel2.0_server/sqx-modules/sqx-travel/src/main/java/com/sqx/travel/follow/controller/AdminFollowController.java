package com.sqx.travel.follow.controller;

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
@Api(value = "管理端-关注", tags = {"管理端-关注"})
@RequestMapping("/admin/follow/")
@RestController
public class AdminFollowController {
    @Resource
    private FollowService followService;

    @ApiOperation("关注用户")
    @PostMapping("save")
    public Result save(@RequestBody FollowSaveBo followSaveBo) {
        return followService.save(followSaveBo);
    }

    @ApiOperation("我的关注")
    @GetMapping("followList")
    public Result followList(Integer page, Integer limit, Long userId) {
        return followService.followList(userId, page, limit);
    }

    @ApiOperation("我的粉丝")
    @GetMapping("fansList")
    public Result fansList(Long userId, Integer page, Integer limit) {
        return followService.fansList(userId, page, limit);
    }
}
