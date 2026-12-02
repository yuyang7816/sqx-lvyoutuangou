package com.sqx.travel.sign.record.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/1/6
 */
@Data
public class CheckInTodayVo {

    @Schema(description = "今日是否签到")
    private Boolean isSign;

    @Schema(description = "连续签到天数")
    private Long consecutiveDays;
}
