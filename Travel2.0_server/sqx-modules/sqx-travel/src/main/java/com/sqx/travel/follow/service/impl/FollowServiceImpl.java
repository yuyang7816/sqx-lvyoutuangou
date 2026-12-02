package com.sqx.travel.follow.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.travel.TravelFollow;
import com.sqx.domain.repository.mapper.travel.TravelFollowMapper;
import com.sqx.domain.repository.service.sys.IUserService;
import com.sqx.domain.repository.service.travel.ITravelFollowService;
import com.sqx.travel.follow.domain.bo.FollowSaveBo;
import com.sqx.travel.follow.domain.vo.TravelFollowVo;
import com.sqx.travel.follow.service.FollowService;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/8/8
 */
@Service
public class FollowServiceImpl implements FollowService {
    @Resource
    private ITravelFollowService travelFollowService;
    @Resource
    private IUserService userService;
    @Resource
    private TravelFollowMapper travelFollowMapper;

    @Override
    public Result save(FollowSaveBo followSaveBo) {
        if (Objects.equals(followSaveBo.getUserId(), followSaveBo.getByUserId())) {
            throw new BizException("不能关注自己");
        }

        QueryWrapper<TravelFollow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelFollow::getUserId, followSaveBo.getUserId())
                .eq(TravelFollow::getByUserId, followSaveBo.getByUserId());
        boolean exists = travelFollowService.exists(queryWrapper);
        if (exists) {
            travelFollowService.remove(queryWrapper);
        } else {
            TravelFollow travelFollow = new TravelFollow();
            travelFollow.setUserId(followSaveBo.getUserId());
            travelFollow.setByUserId(followSaveBo.getByUserId());

            travelFollowService.save(travelFollow);
        }

        return Result.success();
    }

    @Override
    public Result followList(Long userId, Integer page, Integer limit) {
        Page<TravelFollow> initPage = PageUtil.initPage(page, limit);
        QueryWrapper<TravelFollow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelFollow::getUserId, userId)
                .orderByDesc(TravelFollow::getCreateTime);

        IPage<TravelFollow> followIPage = travelFollowService.page(initPage, queryWrapper);
        List<TravelFollowVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(followIPage.getRecords())) {
            for (TravelFollow travelFollow : followIPage.getRecords()) {
                TravelFollowVo vo = new TravelFollowVo();
                BeanUtils.copyProperties(travelFollow, vo);

                UserEntity userInfo = userService.getById(travelFollow.getByUserId());
                if (Objects.nonNull(userInfo)) {
                    vo.setByUserId(userInfo.getUserId());
                    vo.setByUserName(userInfo.getUserName());
                    vo.setByUserAvatar(userInfo.getAvatar());
                }

                voList.add(vo);
            }
        }

        IPage<TravelFollowVo> voIPage = PageUtil.copyPage(followIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result fansList(Long userId, Integer page, Integer limit) {
        Page<TravelFollow> initPage = PageUtil.initPage(page, limit);
        QueryWrapper<TravelFollow> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelFollow::getByUserId, userId)
                .orderByDesc(TravelFollow::getCreateTime);

        IPage<TravelFollow> followIPage = travelFollowService.page(initPage, queryWrapper);
        List<TravelFollowVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(followIPage.getRecords())) {
            for (TravelFollow travelFollow : followIPage.getRecords()) {
                TravelFollowVo vo = new TravelFollowVo();
                BeanUtils.copyProperties(travelFollow, vo);

                UserEntity userInfo = userService.getById(travelFollow.getUserId());
                if (Objects.nonNull(userInfo)) {
                    vo.setUserId(userInfo.getUserId());
                    vo.setUserName(userInfo.getUserName());
                    vo.setUserAvatar(userInfo.getAvatar());

                    boolean exists = travelFollowService.exists(new LambdaQueryWrapper<TravelFollow>()
                            .eq(TravelFollow::getUserId, userId)
                            .eq(TravelFollow::getByUserId, userInfo.getUserId())
                    );
                    vo.setFollow(exists);
                } else{
                    vo.setUserId(travelFollow.getUserId());
                    vo.setFollow(false);
                    vo.setUserName("用户已注销");
                }

                voList.add(vo);
            }
        }

        IPage<TravelFollowVo> voIPage = PageUtil.copyPage(followIPage, voList);
        return Result.success(voIPage);
    }
}
