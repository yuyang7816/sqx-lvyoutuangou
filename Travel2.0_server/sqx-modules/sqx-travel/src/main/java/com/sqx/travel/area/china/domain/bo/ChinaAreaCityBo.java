package com.sqx.travel.area.china.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/7/25
 */
@Data
public class ChinaAreaCityBo {

    @Schema(description = "简称")
    private String shortName;
}
