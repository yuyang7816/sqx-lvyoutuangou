package com.sqx.travel.utils;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/8/15
 *
 * 通用排序字段
 */
@Data
public class SortField {

    @Schema(description = "排序字段")
    private String field;

    @Schema(description = "排序策略")
    private String order;
}
