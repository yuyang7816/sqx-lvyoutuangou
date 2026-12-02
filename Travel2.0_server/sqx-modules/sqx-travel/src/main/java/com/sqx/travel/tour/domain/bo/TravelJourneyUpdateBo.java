package com.sqx.travel.tour.domain.bo;

import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/6
 */
@Data
public class TravelJourneyUpdateBo {

    /**
     * id
     */
    private Long id;

    /**
     * 团游id
     */
    private Long baseInfoId;

    /**
     * 时间段id
     */
    private Long timePeriodId;

    /**
     * 行程
     */
    private String journey;

    /**
     * 行程景点
     */
    private String scenicSpot;

    /**
     * 行程景点图片，支持多个，以逗号分隔
     */
    private String scenicSpotImg;

    /**
     * 上午行程
     */
    private String forenoon;

    /**
     * 上午行程图片，支持多个，以逗号分隔
     */
    private String forenoonImg;

    /**
     * 下午行程
     */
    private String afternoon;

    /**
     * 下午行程图片，支持多个，以逗号分隔
     */
    private String afternoonImg;

    /**
     * 小提示
     */
    private String tips;

    /**
     * 餐饮
     */
    private String repast;

    /**
     * 住宿
     */
    private String hotel;

    /**
     * 交通
     */
    private String transportation;
}
