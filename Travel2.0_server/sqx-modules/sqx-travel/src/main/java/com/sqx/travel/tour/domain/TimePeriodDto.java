package com.sqx.travel.tour.domain;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/8/12
 */
@Data
public class TimePeriodDto {

    private LocalDateTime startTime;

    private LocalDateTime endTime;
}
