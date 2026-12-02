package com.sqx.travel.pay.service;


import com.sqx.common.core.domain.Result;
import com.sqx.travel.pay.domain.BusinessParam;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/4/21
 */
public interface AlipayService {

    Result<String> wapPay(BusinessParam param);

    Result<String> appPay(BusinessParam param);

    Result<String> pagePay(BusinessParam param);

    String notifyUrl(HttpServletRequest request);

    String certNotifyUrl(HttpServletRequest request);

    String returnUrl(HttpServletRequest request);

    String certReturnUrl(HttpServletRequest request);

    /**
     * 退款
     * @param orderNo 订单号
     * @param refundAmount 退款金额
     */
    void refund(String orderNo, BigDecimal refundAmount);
}
