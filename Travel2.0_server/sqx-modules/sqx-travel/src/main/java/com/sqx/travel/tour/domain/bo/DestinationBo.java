package com.sqx.travel.tour.domain.bo;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/8/7
 */
@Data
public class DestinationBo extends PageParam {

    @Schema(description = "城市名称")
    private String areaName;

    @Schema(description = "精选路线 1是 2否")
    private Integer choiceness;

    @Schema(description = "旅游状态 1=上架 2=下架")
    private Integer status;
}
