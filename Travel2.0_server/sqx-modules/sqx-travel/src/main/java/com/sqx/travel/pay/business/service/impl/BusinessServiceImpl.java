package com.sqx.travel.pay.business.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sqx.common.core.exception.BizException;
import com.sqx.domain.repository.entity.sys.PayDetails;
import com.sqx.domain.repository.entity.travel.SelfOrder;
import com.sqx.domain.repository.service.sys.PayDetailsService;
import com.sqx.domain.repository.service.travel.ISelfOrderService;
import com.sqx.domain.repository.service.travel.ITravelApplyInfoService;
import com.sqx.domain.repository.service.travel.ITravelBaseInfoService;
import com.sqx.travel.order.enums.OrderStatus;
import com.sqx.travel.pay.business.service.BusinessService;
import com.sqx.travel.pay.domain.BusinessParam;
import com.sqx.travel.pay.enums.BusinessType;
import com.sqx.travel.vip.plan.db.service.IVipPlanService;
import com.sqx.travel.vip.plan.domain.entity.VipPlan;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Map;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/4/21
 */
@Slf4j
@Service
public class BusinessServiceImpl implements BusinessService {

    @Resource
    private PayDetailsService payDetailsService;
    @Resource
    private IVipPlanService iVipPlanService;
    @Resource
    private ISelfOrderService iSelfOrderService;
    @Resource
    private ITravelBaseInfoService iTravelBaseInfoService;
    @Resource
    private ITravelApplyInfoService iTravelApplyInfoService;

    @Override
    public void process(String orderNo, String platform, BusinessParam param) {
        log.info("支付业务处理");

        if (Objects.equals(param.getBusinessType(), BusinessType.RECHARGE.getCode())) {
            handlerRecharge(orderNo, platform, param);
        } else if (Objects.equals(param.getBusinessType(), BusinessType.VIP.getCode())) {
            handlerVip(orderNo, platform, param);
        } else if (Objects.equals(param.getBusinessType(), BusinessType.ORDER.getCode())) {
            handlerOrder(orderNo, platform, param);
        } else if (Objects.equals(param.getBusinessType(), BusinessType.PUBLISH_NUM.getCode())) {
            handlerPublishNum(orderNo, platform, param);
        } else if (Objects.equals(param.getBusinessType(), BusinessType.DEPOSIT.getCode())) {
            handlerDeposit(orderNo, platform, param);
        } else {
            log.error("不支持的业务类型: {}", param.getBusinessType());
            throw new BizException("不支持的业务类型");
        }
    }

    private void handlerDeposit(String orderNo, String platform, BusinessParam param) {
        Map<String, Object> extensions = param.getExtensions();

        PayDetails payDetails = new PayDetails();
        payDetails.setOrderNo(orderNo);
        payDetails.setUserId(param.getUserId());
        payDetails.setAmount(param.getAmount());
        payDetails.setBusinessType(BusinessType.DEPOSIT.getCode());
        payDetails.setPlatform(platform);
        payDetails.setState(0);
        payDetails.setExtend(JSONObject.toJSONString(extensions));
        payDetails.setTradeType(payDetails.getTradeType());
        payDetailsService.save(payDetails);
    }

    /**
     * 发布次数业务
     * @param orderNo  订单号
     * @param platform 平台
     * @param param    参数
     */
    private void handlerPublishNum(String orderNo, String platform, BusinessParam param) {
        Map<String, Object> extensions = param.getExtensions();

        PayDetails payDetails = new PayDetails();
        payDetails.setOrderNo(orderNo);
        payDetails.setUserId(param.getUserId());
        payDetails.setAmount(param.getAmount());
        payDetails.setBusinessType(BusinessType.PUBLISH_NUM.getCode());
        payDetails.setPlatform(platform);
        payDetails.setState(0);
        payDetails.setExtend(JSONObject.toJSONString(extensions));
        payDetails.setTradeType(payDetails.getTradeType());
        payDetailsService.save(payDetails);
    }

    /**
     * 会员业务
     * @param orderNo  订单号
     * @param platform 平台
     * @param param    参数
     */
    private void handlerVip(String orderNo, String platform, BusinessParam param) {
        Map<String, Object> extensions = param.getExtensions();
        Integer vipPlanId = (Integer) extensions.get("vipPlanId");

        VipPlan vipPlan = iVipPlanService.getById(vipPlanId);
        if (Objects.isNull(vipPlan)) {
            throw new BizException("会员信息不存在");
        }

        PayDetails payDetails = new PayDetails();
        payDetails.setOrderNo(orderNo);
        payDetails.setUserId(param.getUserId());
        payDetails.setAmount(param.getAmount());
        payDetails.setBusinessType(BusinessType.VIP.getCode());
        payDetails.setPlatform(platform);
        payDetails.setState(0);
        payDetails.setExtend(JSONObject.toJSONString(extensions));
        payDetails.setTradeType(payDetails.getTradeType());
        payDetailsService.save(payDetails);
    }

    /**
     * 订单业务
     *
     * @param orderNo  订单号
     * @param platform 平台
     * @param param    参数
     */
    private void handlerOrder(String orderNo, String platform, BusinessParam param) {
        SelfOrder selfOrder = iSelfOrderService.getOne(new LambdaQueryWrapper<SelfOrder>()
                .eq(SelfOrder::getOrderNum, orderNo)
        );
        if (Objects.isNull(selfOrder)) {
            throw new BizException("订单不存在");
        }

        if (!OrderStatus.WAIT.code().equals(selfOrder.getStatus())) {
            throw new BizException("订单状态异常，不能支付");
        }

        PayDetails idePayDetails = payDetailsService.getByOrderNo(orderNo);
        if (Objects.isNull(idePayDetails)) {
            PayDetails payDetails = new PayDetails();
            payDetails.setOrderNo(orderNo);
            payDetails.setUserId(param.getUserId());
            payDetails.setAmount(param.getAmount());
            payDetails.setBusinessType(BusinessType.ORDER.getCode());
            payDetails.setPlatform(platform);
            payDetails.setState(0);
            payDetails.setExtend(JSONObject.toJSONString(param.getExtensions()));
            payDetails.setTradeType(param.getTradeType());
            payDetailsService.save(payDetails);
        } else {
            idePayDetails.setOrderNo(orderNo);
            idePayDetails.setUserId(param.getUserId());
            idePayDetails.setAmount(param.getAmount());
            idePayDetails.setBusinessType(BusinessType.ORDER.getCode());
            idePayDetails.setPlatform(platform);
            idePayDetails.setState(0);
            idePayDetails.setExtend(JSONObject.toJSONString(param.getExtensions()));
            idePayDetails.setTradeType(param.getTradeType());

            payDetailsService.updateById(idePayDetails);
        }
    }

    /**
     * @param platform
     * @param param
     */
    private void handlerRecharge(String orderNo, String platform, BusinessParam param) {
        PayDetails payDetails = new PayDetails();
        payDetails.setOrderNo(orderNo);
        payDetails.setUserId(param.getUserId());
        payDetails.setAmount(param.getAmount());
        payDetails.setBusinessType(BusinessType.RECHARGE.getCode());
        payDetails.setPlatform(platform);
        payDetails.setState(0);
        payDetails.setExtend(JSONObject.toJSONString(param.getExtensions()));
        payDetails.setTradeType(param.getTradeType());
        payDetailsService.save(payDetails);
    }
}
