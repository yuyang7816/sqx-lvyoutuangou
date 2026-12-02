package com.sqx.travel.comment.controller;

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
@Api(value = "管理端-评论", tags = {"管理端-评论"})
@RequestMapping("/admin/comment/")
@RestController
public class AdminCommentController {
    @Resource
    private CommentService commentService;

    @ApiOperation("查询评论")
    @GetMapping("commentList")
    public Result commentList(Integer page, Integer limit, CommentListBo commentListBo) {
        return commentService.commentList(page, limit, commentListBo);
    }

    @ApiOperation("发布评论")
    @PostMapping("saveComment")
    public Result saveComment(@RequestBody @Validated CommentSaveBo commentSaveBo) {
        return commentService.saveComment(commentSaveBo);
    }

    @ApiOperation("删除评论")
    @GetMapping("delete")
    public Result deleteCommentById(Long commentId){
        return commentService.delete(commentId);
    }
}
