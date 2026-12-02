package com.sqx.domain.repository.service.travel.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.entity.travel.UserPointsDetail;
import com.sqx.domain.repository.mapper.travel.UserPointsDetailMapper;
import com.sqx.domain.repository.service.travel.IUserPointsDetailService;
import org.springframework.stereotype.Service;

@Service
public class IUserPointsDetailServiceImpl extends ServiceImpl<UserPointsDetailMapper, UserPointsDetail> implements IUserPointsDetailService {

    @Override
    public void saveSignInPoints(Long userId, Integer points) {
        UserPointsDetail userPointsDetail = new UserPointsDetail();
        userPointsDetail.setUserId(userId);
        userPointsDetail.setTitle("签到");
        userPointsDetail.setContent("签到获得: " + points + "积分");
        userPointsDetail.setPoints(points);
        userPointsDetail.setType(1);

        this.save(userPointsDetail);
    }

    @Override
    public void saveOrderPoints(Long userId, Integer points, String title) {
        UserPointsDetail userPointsDetail = new UserPointsDetail();
        userPointsDetail.setUserId(userId);
        userPointsDetail.setTitle("支付订单");
        userPointsDetail.setContent(String.format("支付报名团游[%s]扣除积分[%d]", title, points));
        userPointsDetail.setPoints(points);
        userPointsDetail.setType(2);

        this.save(userPointsDetail);
    }

    @Override
    public void saveTaskPoints(Long userId, Integer points, String title) {
        UserPointsDetail userPointsDetail = new UserPointsDetail();
        userPointsDetail.setUserId(userId);
        userPointsDetail.setTitle("完成任务");
        userPointsDetail.setContent(String.format("完成任务[%s]获得积分[%d]", title, points));
        userPointsDetail.setPoints(points);
        userPointsDetail.setType(1);

        this.save(userPointsDetail);
    }

    @Override
    public void cancelOrderPoints(Long userId, Integer points) {
        UserPointsDetail userPointsDetail = new UserPointsDetail();
        userPointsDetail.setUserId(userId);
        userPointsDetail.setTitle("取消订单");
        userPointsDetail.setContent(String.format("取消订单回退积分[%d]", points));
        userPointsDetail.setPoints(points);
        userPointsDetail.setType(1);

        this.save(userPointsDetail);
    }
}