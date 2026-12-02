package com.sqx.travel.position.tour.domain.bo;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/11/26
 */
@Data
public class PageBaseInfoBo extends PageParam {

    @Schema(description = "位置ID")
    private Long indexPositionId;

    @Schema(description = "旅游状态")
    private Integer status;
}
