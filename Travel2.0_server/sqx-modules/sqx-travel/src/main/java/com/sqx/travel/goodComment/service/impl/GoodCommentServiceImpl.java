package com.sqx.travel.goodComment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.entity.travel.GoodComment;
import com.sqx.domain.repository.service.travel.IGoodCommentService;
import com.sqx.travel.goodComment.domain.GoodCommentSaveBo;
import com.sqx.travel.goodComment.service.GoodCommentService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Service
public class GoodCommentServiceImpl implements GoodCommentService {
    @Resource
    private IGoodCommentService goodCommentService;

    @Override
    public Result save(GoodCommentSaveBo goodCommentSaveBo) {
        GoodComment goodComment = getGoodCommentByCommentIdAndUserId(goodCommentSaveBo.getCommentId(), goodCommentSaveBo.getUserId());
        if (Objects.isNull(goodComment)) {
            GoodComment goodCommentSaveEntity = new GoodComment();
            BeanUtils.copyProperties(goodCommentSaveBo, goodCommentSaveEntity);
            goodCommentService.save(goodCommentSaveEntity);
        } else {
            goodCommentService.removeById(goodComment);
        }

        return Result.success();
    }

    /**
     * 根据评论id和用户id获取评论点赞信息
     * @return
     */
    private GoodComment getGoodCommentByCommentIdAndUserId(Long commentId, Long userId) {
        QueryWrapper<GoodComment> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(GoodComment::getCommentId, commentId)
                .eq(GoodComment::getUserId, userId);

        return goodCommentService.getOne(queryWrapper);
    }
}
