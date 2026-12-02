package com.sqx.travel.index.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/3/19
 */
@Data
public class TalkStatisticsVO {

    @Schema(description = "动态总数")
    private Long totalCount;

    @Schema(description = "待审核动态数")
    private Long waitExamineCount;

    @Schema(description = "已发布动态数")
    private Long examinePassCount;

    @Schema(description = "已下架动态数")
    private Long examineFailCount;
}
