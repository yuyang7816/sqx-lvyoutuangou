package com.sqx.travel.pay.service;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.pay.domain.BusinessParam;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/4/22
 */
public interface WxPayService {
    <T> Result<T> pay(BusinessParam payParam);

    String notifyUrl(HttpServletRequest request);

    /**
     * 退款
     * @param orderNo 订单号
     * @param amount 订单总金额
     * @param refundAmount 退款金额
     */
    void refund(String orderNo, BigDecimal amount, BigDecimal refundAmount);
}
