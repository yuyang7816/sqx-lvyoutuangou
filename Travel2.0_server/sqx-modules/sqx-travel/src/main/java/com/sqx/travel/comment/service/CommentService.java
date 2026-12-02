package com.sqx.travel.comment.service;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.comment.domain.bo.CommentListBo;
import com.sqx.travel.comment.domain.bo.CommentSaveBo;

/**
 * @author chengming
 * @since 2024/8/7
 */
public interface CommentService {
    Result commentList(Integer page, Integer limit, CommentListBo commentListBo);

    Result saveComment(CommentSaveBo commentSaveBo);

    Result delete(Long commentId);
}
