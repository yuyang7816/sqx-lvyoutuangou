package com.sqx.travel.order.domain.vo;

import com.sqx.domain.repository.entity.travel.SelfOrder;
import com.sqx.domain.repository.entity.travel.TravelApplyInfo;
import com.sqx.domain.repository.entity.travel.TravelBaseInfo;
import com.sqx.domain.repository.entity.travel.TravelTimePeriod;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Data
public class SelfOrderInfoVo extends SelfOrder {
    /**
     * 报名人列表
     */
    private List<TravelApplyInfo> travelApplyInfoList;

    /**
     * 团游信息
     */
    private TravelBaseInfo travelBaseInfo;

    /**
     * 旅游时间段信息
     */
    private TravelTimePeriod travelTimePeriod;
}
