package com.sqx.travel.index.domain.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/10/17
 */
@Data
public class ProductStatisticsVo {

    @ApiModelProperty("总数量")
    private Long baseInfoCount;

    @ApiModelProperty("境外数量")
    private Long overseasCount;

    @ApiModelProperty("境内数量")
    private Long domesticCount;
}
