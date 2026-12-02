package com.sqx.domain.repository.service.travel.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.domain.travel.OrderAdminPageBo;
import com.sqx.domain.repository.domain.travel.OrderAdminPageVo;
import com.sqx.domain.repository.entity.travel.SelfOrder;
import com.sqx.domain.repository.mapper.travel.SelfOrderMapper;
import com.sqx.domain.repository.service.travel.ISelfOrderService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
* @author Administrator
* @description 针对表【self_order】的数据库操作Service实现
* @createDate 2024-08-07 16:42:22
*/
@Service
public class ISelfOrderServiceImpl extends ServiceImpl<SelfOrderMapper, SelfOrder>
    implements ISelfOrderService {

    @Override
    public BigDecimal sum(List<Integer> statusList, LocalDateTime startTime, LocalDateTime endTime) {
        return this.baseMapper.sum(statusList, startTime, endTime);
    }

    @Override
    public IPage<OrderAdminPageVo> adminPage(Page<SelfOrder> initPage, OrderAdminPageBo orderAdminPageBo) {
        return this.baseMapper.adminPage(initPage, orderAdminPageBo);
    }

    @Override
    public void autoVerify() {
        this.baseMapper.autoVerify();
    }

    @Override
    public BigDecimal sumWaitSettleAmount(Long userId) {
        return this.baseMapper.sumWaitSettleAmount(userId);
    }
}




