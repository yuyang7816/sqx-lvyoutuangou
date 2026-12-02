package com.sqx.travel.comment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.domain.travel.CommentVo;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.travel.Comment;
import com.sqx.domain.repository.entity.travel.GoodComment;
import com.sqx.domain.repository.service.sys.CommonInfoService;
import com.sqx.domain.repository.service.sys.IUserService;
import com.sqx.domain.repository.service.travel.ICommentService;
import com.sqx.domain.repository.service.travel.IGoodCommentService;
import com.sqx.travel.comment.domain.bo.CommentListBo;
import com.sqx.travel.comment.domain.bo.CommentSaveBo;
import com.sqx.travel.comment.service.CommentService;
import com.sqx.travel.order.service.SelfOrderService;
import com.sqx.travel.talk.enums.Deleted;
import com.sqx.travel.talk.enums.RecommendEnum;
import com.sqx.travel.talk.utils.BaiDuUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Service
public class CommentServiceImpl implements CommentService {
    @Resource
    private ICommentService commentService;
    @Resource
    private CommonInfoService commonInfoService;
    @Resource
    private IGoodCommentService iGoodCommentService;
    @Resource
    private IUserService iUserService;
    @Resource
    private SelfOrderService selfOrderService;

    @Override
    public Result commentList(Integer page, Integer limit, CommentListBo commentListBo) {
        Page<Comment> initPage = PageUtil.initPage(page, limit);
        QueryWrapper<Comment> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(commentListBo.getTargetId()), Comment::getTargetId, commentListBo.getTargetId())
                .eq(Objects.nonNull(commentListBo.getTargetType()), Comment::getTargetType, commentListBo.getTargetType())
                .eq(Comment::getDeleted, Deleted.NOT_DELETE.code())
                .eq(Objects.nonNull(commentListBo.getUserId()), Comment::getUserId, commentListBo.getUserId())
                .eq(Objects.nonNull(commentListBo.getByUserId()), Comment::getByUserId, commentListBo.getByUserId())
                .orderByDesc(Comment::getCreateTime);

        IPage<Comment> commentIPage = commentService.page(initPage, queryWrapper);

        List<CommentVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(commentIPage.getRecords())) {
            for (Comment comment : commentIPage.getRecords()) {
                CommentVo vo = new CommentVo();
                BeanUtils.copyProperties(comment, vo);

                // 评论图片列表
                if (StringUtils.isNotBlank(comment.getContentImg())) {
                    vo.setContentImgList(Arrays.stream(comment.getContentImg().split(",")).collect(Collectors.toList()));
                }

                // 是否点赞
                if (Objects.nonNull(commentListBo.getUserId())) {
                    Boolean hasGood = iGoodCommentService.checkGood(commentListBo.getUserId(), comment.getCommentId());
                    vo.setHasGood(hasGood);
                }

                // 评论点赞数
                long count = iGoodCommentService.count(new LambdaQueryWrapper<GoodComment>().eq(GoodComment::getCommentId, comment.getCommentId()));
                vo.setLikeCount(count);

                // 发布人信息
                UserEntity userEntity = iUserService.getById(comment.getUserId());
                if (Objects.nonNull(userEntity)) {
                    vo.setUserEntity(userEntity);
                }

                voList.add(vo);
            }
        }

        IPage<CommentVo> voIPage = PageUtil.copyPage(commentIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result saveComment(CommentSaveBo commentSaveBo) {
        String aiExamine = commonInfoService.getCommonValue(850);
        if ("是".equals(aiExamine) && StringUtils.isNotEmpty(commentSaveBo.getContent())) {
            BaiDuUtils.checkAiExamineRes(commentSaveBo.getContent());
        }

        Comment comment = new Comment();
        BeanUtils.copyProperties(commentSaveBo, comment);
        comment.setDeleted(Deleted.NOT_DELETE.code());
        comment.setIsRecommend(RecommendEnum.NO.code());

        commentService.save(comment);

        if (Objects.equals(commentSaveBo.getTargetType(), 2)) {
            selfOrderService.comment(commentSaveBo.getTargetId());
        }

        return Result.success();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result delete(Long commentId) {
        Comment comment = commentService.getById(commentId);
        if (Objects.isNull(comment)) {
            throw new SqxException("评论不存在");
        }

        UpdateWrapper<Comment> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(Comment::getCommentId, commentId)
                .set(Comment::getDeleted, Deleted.DELETED.code());

        commentService.update(new Comment(), updateWrapper);

        // 如果有二级评论，删除二级评论
        if (null != comment.getParentId() && comment.getParentId() == 0) {
            CommentServiceImpl currentProxy = (CommentServiceImpl) AopContext.currentProxy();
            currentProxy.deleteCommentByParentId(comment.getParentId());
        }
        return Result.success();
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteCommentByParentId(Long parentId) {
        UpdateWrapper<Comment> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(Comment::getParentId, parentId)
                .set(Comment::getDeleted, Deleted.DELETED.code());

        commentService.update(new Comment(), updateWrapper);
    }
}
