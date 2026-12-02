package com.sqx.travel.tour.domain.bo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.domain.repository.entity.travel.TravelJourney;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author chengming
 * @since 2024/8/6
 */
@Data
public class TravelTimePeriodSaveBo {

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
     * 结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    /**
     * 状态 1正常 2禁用 3成团人数已满 4已取消
     */
    private Integer status;

    /**
     * 详情图，支持多个，以逗号分隔
     */
    private String detailChart;

    /**
     * 旅游行程列表
     */
    List<TravelJourney> travelJourneyList;
}
