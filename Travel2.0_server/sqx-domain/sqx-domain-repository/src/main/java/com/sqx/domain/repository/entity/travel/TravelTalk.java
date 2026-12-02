package com.sqx.domain.repository.entity.travel;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 动态表
 * @TableName travel_talk
 */
@TableName(value ="travel_talk")
@Data
public class TravelTalk implements Serializable {
    /**
     * 动态id
     */
    @TableId(value = "talk_id", type = IdType.AUTO)
    private Long talkId;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Integer userId;

    @Schema(description = "订单ID")
    private Long orderId;

    private String title;

    /**
     * 内容
     */
    @TableField(value = "content")
    private String content;

    /**
     * 图片
     */
    @TableField(value = "img")
    private String img;

    /**
     * 状态 1待审核 2已发布 3已下架
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 分享次数
     */
    @TableField(value = "share_num")
    private Integer shareNum;

    /**
     * 语音文件
     */
    @TableField(value = "audit_content")
    private String auditContent;

    /**
     * 视频地址
     */
    @TableField(value = "video_url")
    private String videoUrl;

    /**
     * 团游id
     */
    @TableField(value = "base_info_id")
    private Long baseInfoId;

    /**
     * 城市
     */
    @TableField(value = "city")
    private String city;

    /**
     * 地址
     */
    @TableField(value = "address")
    private String address;

    /**
     * 经度
     */
    @TableField(value = "longitude")
    private String longitude;

    /**
     * 纬度
     */
    @TableField(value = "latitude")
    private String latitude;

    /**
     * 区划
     */
    @TableField(value = "district")
    private String district;

    /**
     * 省
     */
    @TableField(value = "province")
    private String province;

    /**
     * 是否推荐 1推荐 2不推荐
     */
    @TableField(value = "is_recommend")
    private Integer isRecommend;

    /**
     * 人气值
     */
    @TableField(value = "popular_value")
    private Integer popularValue;

    /**
     * 是否删除 0未删除 1已删除
     */
    @TableField(value = "deleted")
    private Integer deleted;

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

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}