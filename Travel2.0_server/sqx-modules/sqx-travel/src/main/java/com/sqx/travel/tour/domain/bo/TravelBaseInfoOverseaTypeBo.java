package com.sqx.travel.tour.domain.bo;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/12/1
 */
@Data
public class TravelBaseInfoOverseaTypeBo extends PageParam {

    @Schema(description = "出境游类型 0=推荐 1=环游世界 2=海岛度假 3=暑期游玩")
    private Integer type;
}
