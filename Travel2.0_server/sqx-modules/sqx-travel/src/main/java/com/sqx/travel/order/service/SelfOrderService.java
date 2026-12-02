package com.sqx.travel.order.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.OrderAdminPageBo;
import com.sqx.domain.repository.domain.travel.OrderAdminPageVo;
import com.sqx.travel.order.domain.bo.*;

/**
 * @author chengming
 * @since 2024/8/7
 */
public interface SelfOrderService {
    Result save(SelfOrderSaveBo selfOrderSaveBo);

    Result update(SelfOrderUpdateBo selfOrderUpdateBo);

    Result page(Integer page, Integer limit, Long userId, Integer status);

    Result info(Long userId, Long orderId);

    Result cancel(Long orderId);

    Result changePay(Long orderId);

    Result checkPay(Long orderId);

    Result pay(OrderPayBo orderPayBo);

    Result verify(OrderVerifyBo orderVerifyBo);

    void comment(Long orderId);

    Result<IPage<OrderAdminPageVo>> adminPage(OrderAdminPageBo orderAdminPageBo);

    Result shopCancel(ShopCancelOrderBo shopCancelOrderBo);
}
