package com.sqx.travel.comment.controller;

import com.sqx.auth.app.annotation.Login;
import com.sqx.common.core.domain.Result;
import com.sqx.travel.comment.domain.bo.CommentListBo;
import com.sqx.travel.comment.domain.bo.CommentSaveBo;
import com.sqx.travel.comment.service.CommentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/12
 */
@Api(value = "用户端-评论", tags = {"用户端-评论"})
@RequestMapping("/app/comment/")
@RestController
public class AppCommentController {
    @Resource
    private CommentService commentService;

    @Login
    @ApiOperation("查询评论")
    @GetMapping("commentList")
    public Result commentList(Integer page, Integer limit, CommentListBo commentListBo) {
        return commentService.commentList(page, limit, commentListBo);
    }

    @Login
    @ApiOperation("发布评论")
    @PostMapping("saveComment")
    public Result saveComment(@RequestAttribute Long userId, @RequestBody @Validated CommentSaveBo commentSaveBo) {
        commentSaveBo.setUserId(userId);
        return commentService.saveComment(commentSaveBo);
    }

    @ApiOperation("删除评论")
    @GetMapping("delete")
    public Result deleteCommentById(Long commentId){
        return commentService.delete(commentId);
    }
}
