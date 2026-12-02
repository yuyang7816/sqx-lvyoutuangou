package com.sqx.travel.talk.controller;

import com.sqx.auth.app.annotation.Login;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.TalkLikePageBo;
import com.sqx.travel.goodComment.domain.GoodCommentSaveBo;
import com.sqx.travel.goodComment.service.GoodCommentService;
import com.sqx.travel.goodTalk.domain.GoodTalkSaveBo;
import com.sqx.travel.goodTalk.service.GoodTalkService;
import com.sqx.travel.talk.domain.bo.TalkFollowPageBo;
import com.sqx.domain.repository.domain.travel.TalkPageBo;
import com.sqx.travel.talk.domain.bo.TalkSaveBo;
import com.sqx.travel.talk.domain.bo.TalkUpdateBo;
import com.sqx.travel.talk.service.TalkService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.ibatis.annotations.Param;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Api(value = "用户端-动态", tags = {"用户端-动态"})
@RequestMapping("/app/talk/")
@RestController
public class AppTravelTalkController {
    @Resource
    private TalkService talkService;
    @Resource
    private GoodTalkService goodTalkService;
    @Resource
    private GoodCommentService goodCommentService;

    @ApiOperation("发布动态")
    @PostMapping("save")
    public Result save(@RequestBody @Validated TalkSaveBo talkSaveBo) {
        return talkService.save(talkSaveBo);
    }

    @ApiOperation("修改动态")
    @PostMapping("update")
    public Result update(@RequestBody @Validated TalkUpdateBo talkUpdateBo) {
        return talkService.update(talkUpdateBo);
    }

    @ApiOperation("修改动态状态")
    @PostMapping("/updateStatus")
    public Result updateStatus(Long talkId, @Param("状态 1待审核 2已发布 3已下架") Integer status){
        return talkService.updateStatus(talkId, status);
    }

    @ApiOperation("删除动态")
    @GetMapping("delete")
    public Result delete(Long talkId) {
        return talkService.delete(talkId);
    }

    @Login
    @ApiOperation("动态列表")
    @GetMapping("page")
    public Result page(@RequestAttribute Long userId, Integer page, Integer limit, TalkPageBo talkPageBo) {
        talkPageBo.setCurrUserId(userId);
        return talkService.page(page, limit, talkPageBo);
    }

    @Login
    @ApiOperation("动态详情")
    @GetMapping("info")
    public Result info(@RequestAttribute Long userId, Long talkId) {
        return talkService.info(userId, talkId);
    }

    @ApiOperation("点赞动态/取消点赞动态")
    @PostMapping("/saveGoodTalk")
    public Result saveGoodTalk(@RequestBody GoodTalkSaveBo goodTalkSaveBo){
        return goodTalkService.save(goodTalkSaveBo);
    }

    @ApiOperation("点赞评论/取消点赞评论")
    @PostMapping("/saveGoodComment")
    public Result saveGoodComment(@RequestBody GoodCommentSaveBo goodCommentSaveBo){
        return goodCommentService.save(goodCommentSaveBo);
    }

    @Login
    @ApiOperation("点赞动态列表")
    @GetMapping("likePage")
    public Result likePage(@RequestAttribute Long userId, Integer page, Integer limit, TalkLikePageBo talkLikePageBo) {
        talkLikePageBo.setUserId(userId);
        return talkService.likePage(page, limit, talkLikePageBo);
    }

    @Login
    @ApiOperation("关注人的动态列表")
    @GetMapping("followPage")
    public Result followPage(@RequestAttribute Long userId, Integer page, Integer limit, TalkFollowPageBo talkFollowPageBo) {
        talkFollowPageBo.setUserId(userId);
        return talkService.followPage(page, limit, talkFollowPageBo);
    }
}
