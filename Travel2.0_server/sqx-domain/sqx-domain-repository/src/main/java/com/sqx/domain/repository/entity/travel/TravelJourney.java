package com.sqx.domain.repository.entity.travel;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 旅游行程
 * @TableName travel_journey
 */
@TableName(value ="travel_journey")
@Data
public class TravelJourney implements Serializable {
    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 团游id
     */
    @TableField(value = "base_info_id")
    private Long baseInfoId;

    /**
     * 时间段id
     */
    @TableField(value = "time_period_id")
    private Long timePeriodId;

    /**
     * 行程
     */
    @TableField(value = "journey")
    private String journey;

    /**
     * 行程景点
     */
    @TableField(value = "scenic_spot")
    private String scenicSpot;

    /**
     * 行程景点图片，支持多个，以逗号分隔
     */
    @TableField(value = "scenic_spot_img")
    private String scenicSpotImg;

    /**
     * 上午行程
     */
    @TableField(value = "forenoon")
    private String forenoon;

    /**
     * 上午行程图片，支持多个，以逗号分隔
     */
    @TableField(value = "forenoon_img")
    private String forenoonImg;

    /**
     * 下午行程
     */
    @TableField(value = "afternoon")
    private String afternoon;

    /**
     * 下午行程图片，支持多个，以逗号分隔
     */
    @TableField(value = "afternoon_img")
    private String afternoonImg;

    /**
     * 小提示
     */
    @TableField(value = "tips")
    private String tips;

    /**
     * 餐饮
     */
    @TableField(value = "repast")
    private String repast;

    /**
     * 住宿
     */
    @TableField(value = "hotel")
    private String hotel;

    /**
     * 交通
     */
    @TableField(value = "transportation")
    private String transportation;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}