package com.sqx.domain.repository.domain.travel;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.domain.repository.entity.travel.TravelJourney;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author chengming
 * @since 2024/8/12
 */
@Data
public class TravelTimePeriodInfoVo {

    /**
     * id
     */
    private Long id;

    /**
     * 团游id
     */
    private Long baseInfoId;

    /**
     * 起始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /**
     * 起始时间周几
     */
    private Integer startDayOfWeek;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    /**
     * 结束时间周几
     */
    private Integer endDayOfWeek;

    /**
     * 状态 1正常 2禁用 3成团人数已满 4已取消
     */
    private Integer status;

    /**
     * 详情图，支持多个，以逗号分隔
     */
    private String detailChart;

    /**
     * 当前时间段已约人数
     */
    private Long currNum;

    /**
     * 旅游行程
     */
    private List<TravelJourney> travelJourneyList;
}
