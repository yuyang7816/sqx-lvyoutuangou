package com.sqx.travel.talk.controller;

import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.TalkListBo;
import com.sqx.travel.talk.domain.bo.TalkExamineBo;
import com.sqx.travel.talk.service.TalkService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/8
 */
@Api(value = "管理端-动态", tags = {"管理端-动态"})
@RequestMapping("/admin/talk/")
@RestController
public class AdminTravelTalkController {
    @Resource
    private TalkService talkService;

    @ApiOperation("动态列表")
    @GetMapping("page")
    public Result page(Integer page, Integer limit, TalkListBo talkListBo) {
        return talkService.pageAdmin(page, limit, talkListBo);
    }

    @ApiOperation("审核动态")
    @PostMapping("examine")
    public Result examine(@RequestBody TalkExamineBo talkExamineBo) {
        return talkService.examine(talkExamineBo);
    }

    @ApiOperation("删除动态")
    @GetMapping("delete")
    public Result delete(Long talkId) {
        return talkService.delete(talkId);
    }
}
