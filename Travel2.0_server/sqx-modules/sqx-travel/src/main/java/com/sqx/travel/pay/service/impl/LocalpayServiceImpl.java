package com.sqx.travel.pay.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.GenUtil;
import com.sqx.domain.repository.entity.app.UserMoney;
import com.sqx.domain.repository.entity.app.UserMoneyDetails;
import com.sqx.domain.repository.entity.travel.SelfOrder;
import com.sqx.domain.repository.mapper.app.UserMoneyDao;
import com.sqx.domain.repository.mapper.app.UserMoneyDetailsDao;
import com.sqx.domain.repository.service.travel.ISelfOrderService;
import com.sqx.travel.pay.business.service.BusinessService;
import com.sqx.travel.pay.business.service.CallbackService;
import com.sqx.travel.pay.domain.BusinessParam;
import com.sqx.travel.pay.enums.BusinessType;
import com.sqx.travel.pay.enums.PlatformEnum;
import com.sqx.travel.pay.service.LocalpayService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/8/5
 */
@Slf4j
@Service
public class LocalpayServiceImpl implements LocalpayService {

    @Resource
    private BusinessService businessService;
    @Resource
    private CallbackService callbackService;
    @Resource
    private UserMoneyDao userMoneyDao;
    @Resource
    private UserMoneyDetailsDao userMoneyDetailsDao;
    @Resource
    private ISelfOrderService iSelfOrderService;

    @Override
    public Result<String> pay(BusinessParam param) {
        String orderNo;
        if (Objects.equals(BusinessType.ORDER.getCode(), param.getBusinessType())) {
            Map<String, Object> extensions = param.getExtensions();
            orderNo = (String) extensions.getOrDefault("orderNo", GenUtil.genOrderNo());
        } else {
            orderNo = GenUtil.genOrderNo();
        }

        // 判断余额是否够
        UserMoney userMoney = userMoneyDao.selectOne(new LambdaQueryWrapper<UserMoney>().eq(UserMoney::getUserId, param.getUserId()));
        if (Objects.isNull(userMoney)) {
            throw new BizException("用户钱包不存在");
        }

        if (userMoney.getMoney().compareTo(param.getAmount()) < 0) {
            throw new BizException("余额不足");
        }

        // 处理业务
        businessService.process(orderNo, PlatformEnum.LOCAL.getCode(), param);
        callbackService.successProcess(orderNo, orderNo);

        return Result.success();
    }

    @Override
    public void refund(String orderNo, BigDecimal refundAmount) {
        SelfOrder selfOrder = iSelfOrderService.getOne(new LambdaQueryWrapper<SelfOrder>()
                .eq(SelfOrder::getOrderNum, orderNo)
        );
        if (Objects.isNull(selfOrder)) {
            log.error("退款失败，订单信息不存在: {}", orderNo);
            throw new BizException("退款失败，订单信息不存在");
        }

        userMoneyDao.incr(selfOrder.getUserId(), refundAmount);

        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(selfOrder.getUserId());
        userMoneyDetails.setMoney(refundAmount);
        userMoneyDetails.setTitle("退款");
        userMoneyDetails.setContent("退款: " + refundAmount.setScale(2, RoundingMode.HALF_UP));
        userMoneyDetails.setClassify(3);
        userMoneyDetails.setType(1);
        userMoneyDetailsDao.insert(userMoneyDetails);
    }
}
