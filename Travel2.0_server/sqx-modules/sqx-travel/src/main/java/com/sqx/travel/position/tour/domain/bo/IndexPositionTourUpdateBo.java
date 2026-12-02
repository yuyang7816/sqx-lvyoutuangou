package com.sqx.travel.position.tour.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-24 13:29:30
 */
@Data
public class IndexPositionTourUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "位置id")
    private Long indexPositionId;

    @Schema(description = "团游id")
    private Long travelBaseId;
}
