package com.sqx.travel.tour.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author chengming
 * @since 2024/8/6
 */
@Data
public class TravelBaseInfoUpdateBo {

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
     * 价格
     */
    private BigDecimal price;

    /**
     * 状态 1正常 2禁用
     */
    private Integer status;

    /**
     * 发布者id
     */
    private Long publisherId;

    /**
     * 成团人数
     */
    private Integer number;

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

    @Schema(description = "城市类型 1国内 2境外")
    private Integer cityType;

    @Schema(description = "精选路线 1是 2否")
    private Integer choiceness;

    @Schema(description = "城市")
    private String city;

    @Schema(description = "二维码")
    private String qrCode;

    @Schema(description = "详情图")
    private String detailImg;

    @Schema(description = "出境游类型 1=环游世界 2=海岛度假 3=暑期游玩")
    private Integer type;

    /**
     * 旅游时间段列表
     */
    List<TravelTimePeriodSaveData> travelTimePeriodList;
}
