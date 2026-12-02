package com.sqx.domain.repository.entity.travel;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 旅游基本信息
 * @TableName travel_base_info
 */
@TableName(value ="travel_base_info")
@Data
public class TravelBaseInfo implements Serializable {
    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 团游标题
     */
    @TableField(value = "title")
    private String title;

    /**
     * 团游标签，支持多个，以逗号分隔
     */
    @TableField(value = "tag")
    private String tag;

    /**
     * 出发地
     */
    @TableField(value = "departure_place")
    private String departurePlace;

    /**
     * 集合地点
     */
    @TableField(value = "assembly_place")
    private String assemblyPlace;

    /**
     * 封面图
     */
    @TableField(value = "img_url")
    private String imgUrl;

    /**
     * 轮播图，多个，以逗号分隔
     */
    @TableField(value = "slideshow_img")
    private String slideshowImg;

    /**
     * 价格
     */
    @TableField(value = "price")
    private BigDecimal price;

    /**
     * 状态 1正常 2禁用
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 发布者id
     */
    @TableField(value = "publisher_id")
    private Long publisherId;

    /**
     * 成团人数
     */
    @TableField(value = "number")
    private Integer number;

    /**
     * 餐饮费用说明
     */
    @TableField(value = "repast_expense_desc")
    private String repastExpenseDesc;

    /**
     * 住宿费用说明
     */
    @TableField(value = "hotel_expense_desc")
    private String hotelExpenseDesc;

    /**
     * 交通费用说明
     */
    @TableField(value = "transportation_expense_desc")
    private String transportationExpenseDesc;

    /**
     * 景点门票说明
     */
    @TableField(value = "ticket")
    private String ticket;

    /**
     * 费用不包含说明
     */
    @TableField(value = "expense_exclude")
    private String expenseExclude;

    /**
     * 购买须知
     */
    @TableField(value = "note")
    private String note;

    @Schema(description = "城市类型 1国内 2境外")
    private Integer cityType;

    @Schema(description = "城市")
    private String city;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @Schema(description = "精选路线 1是 2否")
    private Integer choiceness;

    @Schema(description = "浏览次数")
    private Long views;

    @Schema(description = "是否免签 1=免签 2=否")
    private Integer visaExempt;

    @Schema(description = "出境游类型 1=环游世界 2=海岛度假 3=暑期游玩")
    private Integer type;

    @Schema(description = "二维码")
    private String qrCode;

    @Schema(description = "详情图")
    private String detailImg;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}