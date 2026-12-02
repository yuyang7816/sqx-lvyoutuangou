package com.sqx.domain.repository.service.sys;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.CashOutVo;
import com.sqx.domain.repository.entity.sys.CashOut;

import java.math.BigDecimal;

public interface ICashOutService extends IService<CashOut> {

    Result cashMoney(Long userId, BigDecimal money, Integer classify, Integer type);

    IPage<CashOutVo> cashOutList(Page<CashOut> initPage, String userName, String phone, Integer state, Long userId, String startTime, String endTime, Integer classify);
}
