package com.sqx.travel.notification.service.impl;

import com.sqx.common.core.utils.GenUtil;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.travel.TravelBaseInfo;
import com.sqx.domain.repository.service.sys.IUserService;
import com.sqx.domain.repository.service.travel.ITravelBaseInfoService;
import com.sqx.travel.notification.core.model.NotificationRequest;
import com.sqx.travel.notification.core.service.INotificationService;
import com.sqx.travel.notification.service.INotifyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/11/18
 */
@Slf4j
@Service
public class NotifyService implements INotifyService {

    @Resource
    private IUserService iUserService;
    @Resource
    private INotificationService iNotificationService;
    @Resource
    private ITravelBaseInfoService iTravelBaseInfoService;

    @Override
    public void userSaveOrder(Long publisherId, String baseInfoTitle) {
        UserEntity userEntity = iUserService.getById(publisherId);
        if (Objects.isNull(userEntity)) {
            log.error("用户不存在，无法通知");
            return;
        }

        NotificationRequest request = new NotificationRequest();
        request.setUserId(publisherId);
        request.setTitle("用户下单");
        request.setContent(String.format("用户已下单: [%s]", baseInfoTitle));
        request.setCid(userEntity.getClientid());
        request.setType(3);
        request.setMsgNo(GenUtil.genMsgNo());
        request.setClientType("1");

        iNotificationService.send(request);
    }

    @Override
    public void userCancelOrder(String orderNo, Long goodsId) {
        TravelBaseInfo travelBaseInfo = iTravelBaseInfoService.getById(goodsId);
        if (Objects.isNull(travelBaseInfo)) {
            log.error("旅游信息不存在，无法通知");
            return;
        }

        UserEntity userEntity = iUserService.getById(travelBaseInfo.getPublisherId());
        if (Objects.isNull(userEntity)) {
            log.error("用户不存在，无法通知");
            return;
        }

        NotificationRequest request = new NotificationRequest();
        request.setUserId(travelBaseInfo.getPublisherId());
        request.setTitle("用户取消订单");
        request.setContent(String.format("用户取消订单: [%s], 旅游标题: [%s]", orderNo, travelBaseInfo.getTitle()));
        request.setCid(userEntity.getClientid());
        request.setType(3);
        request.setMsgNo(GenUtil.genMsgNo());
        request.setClientType("1");

        iNotificationService.send(request);
    }

    @Override
    public void shopCancelOrder(String orderNo, Long goodsId, Long userId) {
        TravelBaseInfo travelBaseInfo = iTravelBaseInfoService.getById(goodsId);
        if (Objects.isNull(travelBaseInfo)) {
            log.error("旅游信息不存在，无法通知");
            return;
        }

        UserEntity userEntity = iUserService.getById(userId);
        if (Objects.isNull(userEntity)) {
            log.error("用户不存在，无法通知");
            return;
        }

        NotificationRequest request = new NotificationRequest();
        request.setUserId(userId);
        request.setTitle("商家取消订单");
        request.setContent(String.format("商家取消订单: [%s], 旅游标题: [%s]", orderNo, travelBaseInfo.getTitle()));
        request.setCid(userEntity.getClientid());
        request.setType(3);
        request.setMsgNo(GenUtil.genMsgNo());
        request.setClientType("1");

        iNotificationService.send(request);
    }

    @Override
    public void downBaseInfo(Long userId) {
        UserEntity userEntity = iUserService.getById(userId);
        if (Objects.isNull(userEntity)) {
            log.error("用户不存在，无法通知");
            return;
        }

        NotificationRequest request = new NotificationRequest();
        request.setUserId(userId);
        request.setTitle("保证金余额不足");
        request.setContent("保证金余额不足, 所有旅游已下架");
        request.setCid(userEntity.getClientid());
        request.setType(3);
        request.setMsgNo(GenUtil.genMsgNo());
        request.setClientType("1");

        iNotificationService.send(request);
    }
}
