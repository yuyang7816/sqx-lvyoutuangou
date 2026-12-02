package com.sqx.travel.collect.controller;

import com.sqx.auth.app.annotation.Login;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.collect.domain.bo.CollectSaveBo;
import com.sqx.travel.collect.service.CollectService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/9
 */
@Api(value = "用户端-收藏", tags = {"用户端-收藏"})
@RequestMapping("/app/collect/")
@RestController
public class AppCollectController {
    @Resource
    private CollectService collectService;

    @ApiOperation("收藏/取消收藏")
    @PostMapping("save")
    public Result save(@RequestBody CollectSaveBo collectSaveBo) {
        return collectService.save(collectSaveBo);
    }

    @Login
    @ApiOperation("我的收藏列表")
    @GetMapping("list")
    public Result list(Integer page, Integer limit, @RequestAttribute Long userId, Integer collectType) {
        return collectService.list(page, limit, userId, collectType);
    }
}
