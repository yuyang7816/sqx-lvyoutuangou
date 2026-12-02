package com.sqx.travel.tour.domain.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author chengming
 * @since 2024/8/6
 */
@Data
public class TravelGroupTimeVo {
    /**
     * id
     */
    private Long id;

    /**
     * 团游id
     */
    private Long groupTourId;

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
     * 行程景点图片列表
     */
    private List<String> scenicSpotImgList;

    /**
     * 上午行程
     */
    private String forenoon;

    /**
     * 上午行程图片，支持多个，以逗号分隔
     */
    private String forenoonImg;

    /**
     * 上午行程图片列表
     */
    private List<String> forenoonImgList;

    /**
     * 下午行程
     */
    private String afternoon;

    /**
     * 下午行程图片，支持多个，以逗号分隔
     */
    private String afternoonImg;

    /**
     * 下午行程图片列表
     */
    private List<String> afternoonImgList;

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

    /**
     * 详情图，支持多个，以逗号分隔
     */
    private String detailChart;

    /**
     * 详情图列表
     */
    private List<String> detailChartList;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
