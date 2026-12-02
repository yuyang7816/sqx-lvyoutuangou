package com.sqx.travel.tour.service;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.tour.domain.bo.TravelTimePeriodPageBo;
import com.sqx.travel.tour.domain.bo.TravelTimePeriodSaveBo;
import com.sqx.travel.tour.domain.bo.TravelTimePeriodUpdateBo;

/**
 * @author chengming
 * @since 2024/8/6
 */
public interface TravelTimePeriodService {
    Result save(TravelTimePeriodSaveBo travelTimePeriodSaveBo);

    Result update(TravelTimePeriodUpdateBo travelTimePeriodUpdateBo);

    Result delete(Long id);

    Result page(TravelTimePeriodPageBo travelTimePeriodPageBo);
}
