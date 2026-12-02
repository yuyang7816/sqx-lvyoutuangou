package com.sqx.travel.area.country.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/8/7
 */
@Data
public class CountryAreaListBo {

    @Schema(description = "国家名称")
    private String countryName;
}
