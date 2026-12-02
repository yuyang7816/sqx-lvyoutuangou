package com.sqx.travel.tour.domain.bo;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/12/25
 */
@Data
public class TravelTimePeriodPageBo extends PageParam {

    @Schema(description = "旅游ID")
    private Long baseInfoId;
}
