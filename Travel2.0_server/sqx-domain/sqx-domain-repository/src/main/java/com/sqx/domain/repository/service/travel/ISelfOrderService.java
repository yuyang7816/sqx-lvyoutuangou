package com.sqx.domain.repository.service.travel;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.domain.repository.domain.travel.OrderAdminPageBo;
import com.sqx.domain.repository.domain.travel.OrderAdminPageVo;
import com.sqx.domain.repository.entity.travel.SelfOrder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
* @author Administrator
* @description 针对表【self_order】的数据库操作Service
* @createDate 2024-08-07 16:42:22
*/
public interface ISelfOrderService extends IService<SelfOrder> {

    BigDecimal sum(List<Integer> statusList, LocalDateTime startTime, LocalDateTime endTime);

    IPage<OrderAdminPageVo> adminPage(Page<SelfOrder> initPage, OrderAdminPageBo orderAdminPageBo);

    void autoVerify();

    BigDecimal sumWaitSettleAmount(Long userId);
}
