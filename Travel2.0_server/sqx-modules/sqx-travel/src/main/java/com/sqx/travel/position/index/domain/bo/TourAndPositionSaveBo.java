package com.sqx.travel.position.index.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/7/24
 */
@Data
public class TourAndPositionSaveBo {

    @Schema(description = "位置id")
    private Long indexPositionId;

    @Schema(description = "团游id")
    private Long tourId;
}
