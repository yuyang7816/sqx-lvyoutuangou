package com.sqx.travel.pay.service;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.pay.domain.BusinessParam;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/8/5
 */
public interface LocalpayService {
    Result<String> pay(BusinessParam param);

    /**
     * 退款
     * @param orderNo 订单号
     * @param refundAmount 退款金额
     */
    void refund(String orderNo, BigDecimal refundAmount);
}
