package com.sqx.travel.destination.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/11/28
 */
@Data
public class DestinationListBo {

    @Schema(description = "城市")
    private String city;

    @Schema(description = "热门 1=是 2=否")
    private Integer popular;

    @Schema(description = "精选 1=是 2=否")
    private Integer choiceness;

    @Schema(description = "境外 1=是 2=否")
    private Integer overseas;
}
