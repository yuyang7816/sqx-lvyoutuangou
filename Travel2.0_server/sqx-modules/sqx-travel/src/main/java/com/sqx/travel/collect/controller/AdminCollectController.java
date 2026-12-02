package com.sqx.travel.collect.controller;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.collect.service.CollectService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/9
 */
@Api(value = "管理端-收藏", tags = {"管理端-收藏"})
@RequestMapping("/admin/collect/")
@RestController
public class AdminCollectController {
    @Resource
    private CollectService collectService;

    @ApiOperation("我的收藏列表")
    @GetMapping("list")
    public Result list(Integer page, Integer limit, Long userId, Integer collectType) {
        return collectService.list(page, limit, userId, collectType);
    }
}
