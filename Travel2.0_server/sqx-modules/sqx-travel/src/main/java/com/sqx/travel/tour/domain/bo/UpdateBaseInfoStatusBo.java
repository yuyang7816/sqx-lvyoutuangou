package com.sqx.travel.tour.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/12/19
 */
@Data
public class UpdateBaseInfoStatusBo {

    @Schema(description = "旅游ID")
    private Long baseInfoId;

    @Schema(description = "状态 1正常 2禁用")
    private Integer status;
}
