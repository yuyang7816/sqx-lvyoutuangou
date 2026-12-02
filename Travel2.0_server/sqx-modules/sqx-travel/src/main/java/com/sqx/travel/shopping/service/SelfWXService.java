package com.sqx.travel.shopping.service;

import com.sqx.travel.shopping.domain.PrescriptionPayBo;
import com.sqx.travel.shopping.utils.Result;

import java.math.BigDecimal;
import java.util.Map;

public interface SelfWXService {

    /**
     * 微信支付
     * @param ordersId
     * @param type
     * @return
     * @throws Exception
     */
    Map doUnifiedOrder(Long ordersId, Integer type, Long userId) throws Exception;

    Map doUnifiedOrders(String payNum, Integer type, Long userId, BigDecimal payMoney) throws Exception;

    /**
     * 支付回调
     * @param resXml
     * @return
     */
    String payBack(String resXml);
    String payBacks(String resXml);
    String payBackjs(String resXml);

    String payBacksCart(String resXml,Integer type);

    //退款
    boolean refund(Long ordersId);

    Result prescriptionPay(PrescriptionPayBo prescriptionPayBo);
}