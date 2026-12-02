package com.sqx.travel.talk.service.impl;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.domain.travel.*;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.travel.*;
import com.sqx.domain.repository.mapper.travel.CommentMapper;
import com.sqx.domain.repository.mapper.travel.TravelTalkMapper;
import com.sqx.domain.repository.service.sys.CommonInfoService;
import com.sqx.domain.repository.service.sys.IUserService;
import com.sqx.domain.repository.service.travel.*;
import com.sqx.travel.talk.domain.bo.TalkExamineBo;
import com.sqx.travel.talk.domain.bo.TalkFollowPageBo;
import com.sqx.travel.talk.domain.bo.TalkSaveBo;
import com.sqx.travel.talk.domain.bo.TalkUpdateBo;
import com.sqx.travel.talk.enums.Deleted;
import com.sqx.travel.talk.enums.RecommendEnum;
import com.sqx.travel.talk.enums.TalkStatus;
import com.sqx.travel.talk.service.TalkService;
import com.sqx.travel.talk.utils.BaiDuUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Slf4j
@Service
public class TalkServiceImpl implements TalkService {
    @Resource
    private ITravelTalkService travelTalkService;
    @Resource
    private CommonInfoService commonInfoService;
    @Resource
    private ITravelBaseInfoService travelBaseInfoService;
    @Resource
    private TravelTalkMapper travelTalkMapper;
    @Resource
    private CommentMapper commentMapper;
    @Resource
    private IGoodTalkService goodTalkService;
    @Resource
    private IUserService iUserService;
    @Resource
    private ITravelFollowService iTravelFollowService;
    @Resource
    private ISelfOrderService iSelfOrderService;

    @Override
    public Result save(TalkSaveBo talkSaveBo) {
        TravelTalk travelTalk = new TravelTalk();
        BeanUtils.copyProperties(talkSaveBo, travelTalk);
        travelTalk.setShareNum(0);
        travelTalk.setIsRecommend(RecommendEnum.NO.code());
        travelTalk.setPopularValue(0);
        travelTalk.setDeleted(Deleted.NOT_DELETE.code());

        // 是否开启ai审核
        String aiExamine = commonInfoService.getCommonValue(850);
        if (!Objects.equals("是", aiExamine)) {
            travelTalk.setStatus(TalkStatus.WAIT.code());
        } else {
            aiExamineOpt(talkSaveBo.getContent());
            travelTalk.setStatus(TalkStatus.HAS_PUBLISHED.code());
        }

        travelTalkService.save(travelTalk);

        // 保存后操作，发送通知消息、自动评论等 暂时先不做
        return Result.success();
    }

    @Override
    public Result update(TalkUpdateBo talkUpdateBo) {
        TravelTalk travelTalk = new TravelTalk();
        BeanUtils.copyProperties(talkUpdateBo, travelTalk);
        // 是否开启ai审核
        String aiExamine = commonInfoService.getCommonValue(850);
        if (!Objects.equals("是", aiExamine)) {
            travelTalk.setStatus(TalkStatus.WAIT.code());
        } else {
            aiExamineOpt(talkUpdateBo.getContent());
            travelTalk.setStatus(TalkStatus.HAS_PUBLISHED.code());
        }

        travelTalkService.updateById(travelTalk);
        return Result.success();
    }

    @Override
    public Result updateStatus(Long talkId, Integer status) {
        UpdateWrapper<TravelTalk> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(TravelTalk::getTalkId, talkId)
                .set(TravelTalk::getStatus, status);

        travelTalkService.update(new TravelTalk(), updateWrapper);
        return Result.success();
    }

    @Override
    public Result delete(Long talkId) {
        if (!checkTalkExistById(talkId)) {
            throw new SqxException("动态信息不存在");
        }

        travelTalkService.removeById(talkId);
        return Result.success();
    }

    @Override
    public Result page(Integer page, Integer limit, TalkPageBo talkPageBo) {
        Page<TravelTalk> initPage = PageUtil.initPage(page, limit);
        IPage<TravelTalk> talkIPage = travelTalkService.pageInfo(initPage, talkPageBo);

        List<TravelTalkInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(talkIPage.getRecords())) {
            for (TravelTalk travelTalk : talkIPage.getRecords()) {
                TravelTalkInfoVo vo = new TravelTalkInfoVo();
                BeanUtils.copyProperties(travelTalk, vo);
                // 点赞次数
                long goodTalkCount = goodTalkService.count(new QueryWrapper<GoodTalk>().lambda().eq(GoodTalk::getTalkId, travelTalk.getTalkId()));

                // 浏览数量


                // 发布人信息
                UserEntity userEntity = iUserService.getById(travelTalk.getUserId());

                // 是否点赞
                boolean exists = goodTalkService.exists(new LambdaQueryWrapper<GoodTalk>()
                        .eq(GoodTalk::getTalkId, travelTalk.getTalkId())
                        .eq(GoodTalk::getUserId, talkPageBo.getCurrUserId())
                );

                // 是否关注
                boolean hasFollow = iTravelFollowService.exists(new LambdaQueryWrapper<TravelFollow>()
                        .eq(TravelFollow::getByUserId, travelTalk.getUserId())
                );

                // 动态关联的订单信息
                SelfOrder order = iSelfOrderService.getById(travelTalk.getOrderId());
                if (Objects.nonNull(order)) {
                    vo.setOrderInfo(order);
                }

                // 动态关联的团游信息
                TravelBaseInfo travelBaseInfo = travelBaseInfoService.getById(travelTalk.getBaseInfoId());
                if (Objects.nonNull(travelBaseInfo)) {
                    vo.setTravelBaseInfo(travelBaseInfo);
                }

                vo.setHasFollow(hasFollow);
                vo.setHasGood(exists);
                vo.setGoodTalkCount(goodTalkCount);
                vo.setUserEntity(userEntity);

                voList.add(vo);
            }
        }

        IPage<TravelTalkInfoVo> voIPage = PageUtil.copyPage(talkIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result info(Long userId, Long talkId) {
        TravelTalkInfoVo vo = new TravelTalkInfoVo();

        TravelTalk travelTalk = travelTalkService.getById(talkId);
        if (Objects.isNull(travelTalk)) {
            throw new SqxException("动态信息不存在");
        }
        BeanUtils.copyProperties(travelTalk, vo);

        // 查询团游基本信息
        if (Objects.nonNull(travelTalk.getBaseInfoId())) {
            TravelBaseInfo travelBaseInfo = travelBaseInfoService.getById(travelTalk.getBaseInfoId());
            vo.setTravelBaseInfo(travelBaseInfo);
        }

        // 动态评论列表
        List<CommentVo> commentList = commentMapper.getTalkCommentList(travelTalk.getTalkId());
        vo.setCommentList(commentList);

        // 是否点赞过这条评论
        Boolean hasGood = getHasGood(travelTalk.getTalkId(), userId);
        vo.setHasGood(hasGood);

        // 增加人气值
        travelTalkService.incrPopularValue(travelTalk.getTalkId(), 1);

        return Result.success(vo);
    }

    private Boolean getHasGood(Long talkId, Long userId) {
        QueryWrapper<GoodTalk> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(GoodTalk::getTalkId, talkId)
                .eq(GoodTalk::getUserId, userId);
        return goodTalkService.exists(queryWrapper);
    }

    @Override
    public Result pageAdmin(Integer page, Integer limit, TalkListBo talkListBo) {
        Page<TravelTalk> initPage = PageUtil.initPage(page, limit);
        IPage<TravelTalkInfoVo> travelTalkIPage = travelTalkMapper.pageAdmin(initPage, talkListBo);

        return Result.success(travelTalkIPage);
    }

    @Override
    public Result examine(TalkExamineBo talkExamineBo) {
        TravelTalk travelTalk = travelTalkService.getById(talkExamineBo.getId());
        if (Objects.isNull(travelTalk)) {
            throw new SqxException("动态信息不存在");
        }
        if (!Objects.equals(travelTalk.getStatus(), TalkStatus.WAIT.code())) {
            throw new SqxException("动态当前状态不需要审核");
        }

        UpdateWrapper<TravelTalk> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(TravelTalk::getTalkId, talkExamineBo.getId())
                .set(TravelTalk::getStatus, talkExamineBo.getStatus());

        // TODO 审核未通过理由

        travelTalkService.update(new TravelTalk(), updateWrapper);
        return Result.success();
    }

    @Override
    public Result likePage(Integer page, Integer limit, TalkLikePageBo talkLikePageBo) {
        Page<TravelTalk> initPage = PageUtil.initPage(page, limit);

        IPage<TravelTalk> travelTalkIPage = goodTalkService.likePage(initPage, talkLikePageBo);
        List<TravelTalkInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(travelTalkIPage.getRecords())) {
            for (TravelTalk travelTalk : travelTalkIPage.getRecords()) {
                TravelTalkInfoVo vo = new TravelTalkInfoVo();
                BeanUtils.copyProperties(travelTalk, vo);
                // 点赞次数
                long goodTalkCount = goodTalkService.count(new QueryWrapper<GoodTalk>().lambda().eq(GoodTalk::getTalkId, travelTalk.getTalkId()));

                // 发布人信息
                UserEntity userEntity = iUserService.getById(travelTalk.getUserId());

                // 是否点赞
                boolean exists = goodTalkService.exists(new LambdaQueryWrapper<GoodTalk>()
                        .eq(GoodTalk::getTalkId, travelTalk.getTalkId())
                        .eq(GoodTalk::getUserId, talkLikePageBo.getUserId())
                );

                vo.setHasGood(exists);
                vo.setGoodTalkCount(goodTalkCount);
                vo.setUserEntity(userEntity);

                voList.add(vo);
            }
        }

        IPage<TravelTalkInfoVo> voIPage = PageUtil.copyPage(travelTalkIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result followPage(Integer page, Integer limit, TalkFollowPageBo talkFollowPageBo) {
        Page<TravelTalk> initPage = PageUtil.initPage(page, limit);

        IPage<TravelTalk> travelTalkIPage = iTravelFollowService.followPage(initPage, talkFollowPageBo.getUserId());
        List<TravelTalkInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(travelTalkIPage.getRecords())) {
            for (TravelTalk travelTalk : travelTalkIPage.getRecords()) {
                TravelTalkInfoVo vo = new TravelTalkInfoVo();
                BeanUtils.copyProperties(travelTalk, vo);
                // 点赞次数
                long goodTalkCount = goodTalkService.count(new QueryWrapper<GoodTalk>().lambda().eq(GoodTalk::getTalkId, travelTalk.getTalkId()));

                // 发布人信息
                UserEntity userEntity = iUserService.getById(travelTalk.getUserId());

                // 是否点赞
                boolean exists = goodTalkService.exists(new LambdaQueryWrapper<GoodTalk>()
                        .eq(GoodTalk::getTalkId, travelTalk.getTalkId())
                        .eq(GoodTalk::getUserId, talkFollowPageBo.getUserId())
                );

                vo.setHasGood(exists);
                vo.setGoodTalkCount(goodTalkCount);
                vo.setUserEntity(userEntity);

                voList.add(vo);
            }
        }

        IPage<TravelTalkInfoVo> voIPage = PageUtil.copyPage(travelTalkIPage, voList);
        return Result.success(voIPage);
    }

    /**
     * 校验动态是否存在
     * @param talkId
     * @return
     */
    private boolean checkTalkExistById(Long talkId) {
        QueryWrapper<TravelTalk> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelTalk::getTalkId, talkId)
                .eq(TravelTalk::getDeleted, Deleted.NOT_DELETE.code());

        return travelTalkService.exists(queryWrapper);
    }

    /**
     * ai审核
     * @param content
     */
    private void aiExamineOpt(String content) {
        JSONObject baiDuText = BaiDuUtils.auditBaiDuText(content);
        if (Objects.isNull(baiDuText)) {
            throw new SqxException("文本审核失败");
        }

        log.info("百度云审核动态内容返回值：" + baiDuText.toJSONString());

        String conclusionType = baiDuText.getString("conclusionType");
        if (!"1".equals(conclusionType)) {
            JSONArray data = baiDuText.getJSONArray("data");
            JSONArray hits = data.getJSONObject(0).getJSONArray("hits");
            JSONArray words = hits.getJSONObject(0).getJSONArray("words");
            if (!words.isEmpty()) {
                String string = words.getString(0);
                throw new SqxException("内容不合规关键词: " + string);
            } else {
                throw new SqxException("内容不合规");
            }
        }
    }
}
