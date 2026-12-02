package com.sqx.domain.repository.domain.travel;

import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2024/8/6
 */
@Data
public class TravelTimePeriodVo {

    private String date;

    /**
     * 旅游时间段
     */
    List<TravelTimePeriodInfoVo> travelTimePeriodList;
}
