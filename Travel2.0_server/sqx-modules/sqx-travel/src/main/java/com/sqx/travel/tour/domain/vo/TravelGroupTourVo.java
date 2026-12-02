package com.sqx.travel.tour.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author chengming
 * @since 2024/8/6
 */
@Data
public class TravelGroupTourVo {

    /**
     * id
     */
    private Long id;

    /**
     * 团游标题
     */
    private String title;

    /**
     * 团游标签，支持多个，以逗号分隔
     */
    private String tag;

    /**
     * 团游标签列表
     */
    private List<String> tagList;

    /**
     * 出发地
     */
    private String departurePlace;

    /**
     * 集合地点
     */
    private String assemblyPlace;

    /**
     * 封面图
     */
    private String imgUrl;

    /**
     * 轮播图，多个，以逗号分隔
     */
    private String slideshowImg;

    /**
     * 轮播图列表
     */
    private List<String> slideshowImgList;

    /**
     * 餐饮费用说明
     */
    private String repastExpenseDesc;

    /**
     * 住宿费用说明
     */
    private String hotelExpenseDesc;

    /**
     * 交通费用说明
     */
    private String transportationExpenseDesc;

    /**
     * 景点门票说明
     */
    private String ticket;

    /**
     * 费用不包含说明
     */
    private String expenseExclude;

    /**
     * 购买须知
     */
    private String note;

    /**
     * 状态 1正常 2禁用 3成团人数已满
     */
    private Integer status;

    /**
     * 发布者id
     */
    private Long publisherId;

    /**
     * 价格
     */
    private BigDecimal price;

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

    /**
     * 旅游时间列表
     */
    private List<TravelGroupTimeVo> travelGroupTimeList;
}
