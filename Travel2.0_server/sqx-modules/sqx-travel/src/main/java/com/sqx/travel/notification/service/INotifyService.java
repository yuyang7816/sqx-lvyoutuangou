package com.sqx.travel.notification.service;

/**
 * @author chengming
 * @since 2025/11/18
 *
 * 业务通知
 */
public interface INotifyService {

    /**
     * 用户下单通知商户
     * @param publisherId 发布者ID
     * @param baseInfoTitle 旅游信息标题
     */
    void userSaveOrder(Long publisherId, String baseInfoTitle);

    /**
     * 用户取消订单
     * @param orderNo 订单号
     * @param goodsId 旅游ID
     */
    void userCancelOrder(String orderNo, Long goodsId);

    /**
     * 商户取消订单
     * @param orderNo 订单号
     * @param goodsId 旅游ID
     * @param userId 用户ID
     */
    void shopCancelOrder(String orderNo, Long goodsId, Long userId);

    /**
     * 保证金不足导致下架所有旅游
     * @param userId 商家用户ID
     */
    void downBaseInfo(Long userId);
}
