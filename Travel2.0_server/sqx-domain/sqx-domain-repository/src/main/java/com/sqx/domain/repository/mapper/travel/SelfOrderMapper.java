package com.sqx.domain.repository.mapper.travel;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.domain.repository.domain.travel.OrderAdminPageBo;
import com.sqx.domain.repository.domain.travel.OrderAdminPageVo;
import com.sqx.domain.repository.entity.travel.SelfOrder;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
* @author Administrator
* @description 针对表【self_order】的数据库操作Mapper
* @createDate 2024-08-07 16:42:22
* @Entity com.sqx.domain.repository.entity.travel.SelfOrder
*/
public interface SelfOrderMapper extends BaseMapper<SelfOrder> {

    BigDecimal sum(@Param("statusList") List<Integer> statusList, @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    IPage<OrderAdminPageVo> adminPage(Page<SelfOrder> initPage, @Param("param") OrderAdminPageBo orderAdminPageBo);

    void autoVerify();

    BigDecimal sumWaitSettleAmount(@Param("userId") Long userId);
}




