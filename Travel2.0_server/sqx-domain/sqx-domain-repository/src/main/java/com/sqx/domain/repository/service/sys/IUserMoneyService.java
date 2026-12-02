package com.sqx.domain.repository.service.sys;


import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.domain.repository.entity.app.UserMoney;

import java.math.BigDecimal;

public interface IUserMoneyService extends IService<UserMoney> {

    UserMoney getUserMoneyByUserId(Long userId);

    void updateMoney(int type, Long userId, BigDecimal payMoney);

    void rateParentUserMoney(BigDecimal money, Long userId ,String ordersNo);

    void incr(Long userId, BigDecimal money);

    void decr(Long userId, BigDecimal money);
}
