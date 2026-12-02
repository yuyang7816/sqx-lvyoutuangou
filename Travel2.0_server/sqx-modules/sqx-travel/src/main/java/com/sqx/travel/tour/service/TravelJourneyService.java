package com.sqx.travel.tour.service;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.tour.domain.bo.TravelJourneyPageBo;
import com.sqx.travel.tour.domain.bo.TravelJourneySaveBo;
import com.sqx.travel.tour.domain.bo.TravelJourneyUpdateBo;

/**
 * @author chengming
 * @since 2024/8/6
 */
public interface TravelJourneyService {
    Result save(TravelJourneySaveBo travelJourneySaveBo);

    Result update(TravelJourneyUpdateBo travelJourneyUpdateBo);

    Result info(Long id);

    Result getInfoByTimePeriodId(Long timePeriodId);

    Result delete(Long id);

    Result deleteInfoByTimePeriodId(Long timePeriodId);

    Result page(TravelJourneyPageBo travelJourneyPageBo);
}
