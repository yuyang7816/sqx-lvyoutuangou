package com.sqx.travel.pay.service.impl;

import cn.hutool.core.util.XmlUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.binarywang.wxpay.bean.notify.WxPayNotifyResponse;
import com.github.binarywang.wxpay.exception.WxPayException;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.GenUtil;
import com.sqx.common.pay.platform.wechat.WechatPay;
import com.sqx.common.pay.platform.wechat.domain.WxPayConfigParam;
import com.sqx.domain.repository.entity.sys.PayDetails;
import com.sqx.domain.repository.service.sys.CommonInfoService;
import com.sqx.domain.repository.service.sys.PayDetailsService;
import com.sqx.travel.pay.business.service.BusinessService;
import com.sqx.travel.pay.business.service.CallbackService;
import com.sqx.travel.pay.domain.BusinessParam;
import com.sqx.travel.pay.domain.WxPayParam;
import com.sqx.travel.pay.enums.BusinessType;
import com.sqx.travel.pay.enums.PlatformEnum;
import com.sqx.travel.pay.enums.WxTradeType;
import com.sqx.travel.pay.service.WxPayService;
import com.sqx.travel.pay.utils.PayUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.Map;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/4/22
 */
@Slf4j
@Service
public class WxPayServiceImpl implements WxPayService {

    /**
     * 微信支付成功回调地址
     */
    public static final String NOTIFY_URL = "/sqx_fast/app/wxpay/notifyUrl";
    public static final String REFUND_URL = "/sqx_fast/app/wxpay/refundUrl";

    @Autowired
    private BusinessService businessService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private CallbackService callbackService;
    @Resource
    private PayDetailsService payDetailsService;

    @Override
    public <T> Result<T> pay(BusinessParam param) {
        String orderNo;
        if (Objects.equals(BusinessType.ORDER.getCode(), param.getBusinessType())) {
            Map<String, Object> extensions = param.getExtensions();
            orderNo = (String) extensions.getOrDefault("orderNo", GenUtil.genOrderNo());
        } else {
            orderNo = GenUtil.genOrderNo();
        }

        String subject = "订单标题";

        // 处理业务
        businessService.process(orderNo, PlatformEnum.WX.getCode(), param);

        WxPayParam wxPayParam = param.getWxPayParam();
        WxPayConfigParam wxPayConfigParam = buildWxPayConfigParam(wxPayParam);
        T res;
        try {
            res = WechatPay.pay(orderNo, String.valueOf(param.getAmount()), subject, wxPayConfigParam);
        } catch (WxPayException e) {
            e.printStackTrace();
            throw new BizException("交易失败");
        }

        return Result.success(res);
    }

    @Override
    public String notifyUrl(HttpServletRequest request) {
        log.info("进入微信回调");
        String xml = PayUtil.requestToXml(request);
        Map<String, Object> xmlMap = XmlUtil.xmlToMap(xml);

        try {
            callbackService.successProcess((String) xmlMap.get("out_trade_no"), (String) xmlMap.get("transaction_id"));
        } catch (Exception e) {
            log.error("微信回调结果异常,异常原因{}", e.getMessage());
            return WxPayNotifyResponse.fail(e.getMessage());
        }

        return WxPayNotifyResponse.success("处理成功");
    }

    @Override
    public void refund(String orderNo, BigDecimal amount, BigDecimal refundAmount) {
        PayDetails payDetails = payDetailsService.getOne(new LambdaQueryWrapper<PayDetails>()
                .eq(PayDetails::getOrderNo, orderNo)
        );
        if (Objects.isNull(payDetails)) {
            throw new BizException("支付信息不存在");
        }

        WxPayConfigParam wxPayConfigParam = new WxPayConfigParam();
        String appId = getWxPayAppId(payDetails.getTradeType());
        wxPayConfigParam.setAppId(appId);

        String mchId = commonInfoService.getCommonValue(76);
        wxPayConfigParam.setMchId(mchId);

        String mchKey = commonInfoService.getCommonValue(75);
        wxPayConfigParam.setMchKey(mchKey);

        String keyPath = commonInfoService.getCommonValue(457);
        wxPayConfigParam.setKeyPath(keyPath);

        wxPayConfigParam.setTradeType(payDetails.getTradeType());
        String domain = commonInfoService.getCommonValue(19);
        wxPayConfigParam.setNotifyUrl(domain + REFUND_URL);

        try {
            WechatPay.refund(orderNo, amount, refundAmount, wxPayConfigParam);
        } catch (WxPayException e) {
            log.error("微信退款失败: {}", e.getMessage());
            e.printStackTrace();
            throw new BizException("微信退款失败");
        }
    }

    private WxPayConfigParam buildWxPayConfigParam(WxPayParam wxPayParam) {
        WxPayConfigParam wxPayConfigParam = new WxPayConfigParam();

        String appId = getWxPayAppId(wxPayParam.getTradeType());
        wxPayConfigParam.setAppId(appId);

        String mchId = commonInfoService.getCommonValue(76);
        wxPayConfigParam.setMchId(mchId);

        String mchKey = commonInfoService.getCommonValue(75);
        wxPayConfigParam.setMchKey(mchKey);

        String keyPath = commonInfoService.getCommonValue(457);
        wxPayConfigParam.setKeyPath(keyPath);

        wxPayConfigParam.setTradeType(wxPayParam.getTradeType());

        String domain = commonInfoService.getCommonValue(Integer.valueOf(wxPayParam.getClientId()));
        wxPayConfigParam.setNotifyUrl(domain + NOTIFY_URL);

        wxPayConfigParam.setOpenId(wxPayParam.getOpenId());

        return wxPayConfigParam;
    }

    /**
     * 获取微信支付appid
     * @param tradeType 交易类型 JSAPI-公众号支付 NATIVE-原生扫码支付 APP-app支付
     */
    private String getWxPayAppId(String tradeType) {
        String appId;
        if (Objects.equals(tradeType, WxTradeType.JSAPI.getCode())) {
            appId = commonInfoService.getCommonValue(45);
        } else if (Objects.equals(tradeType, WxTradeType.NATIVE.getCode())) {
            appId = commonInfoService.getCommonValue(455);
        } else if (Objects.equals(tradeType, WxTradeType.APP.getCode())) {
            appId = commonInfoService.getCommonValue(456);
        } else {
            log.error("不支持的交易类型: {}", tradeType);
            throw new BizException("不支持的交易类型");
        }

        return appId;
    }
}
