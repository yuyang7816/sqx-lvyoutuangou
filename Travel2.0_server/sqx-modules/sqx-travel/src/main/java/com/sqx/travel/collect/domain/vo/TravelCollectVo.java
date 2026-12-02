package com.sqx.travel.collect.domain.vo;

import com.sqx.domain.repository.entity.travel.TravelBaseInfo;
import com.sqx.domain.repository.entity.travel.TravelCollect;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/9
 */
@Data
public class TravelCollectVo {

    /**
     * 收藏信息
     */
    private TravelCollect travelCollect;

    /**
     * 团游基本信息
     */
    private TravelBaseInfo travelBaseInfo;

    /**
     * 出游人数
     */
    private Long applyCount;
}
