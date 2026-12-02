package com.sqx.domain.repository.domain.travel;

import com.sqx.domain.repository.entity.travel.TravelBaseInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2024/8/6
 */
@Data
public class TravelBaseInfoVo extends TravelBaseInfo {
    /**
     * 发布者id
     */
    private Long publisherId;

    /**
     * 发布者姓名
     */
    private String publisherName;

    /**
     * 发布者头像
     */
    private String publisherAvatar;

    /**
     * 成团人数
     */
    private Integer number;

    /**
     * 旅游时间段列表
     */
    private List<TravelTimePeriodVo> travelTimePeriodVoList;

    /**
     * 已售数量
     */
    private Long soldNum;

    @Schema(description = "是否收藏")
    private Boolean hasCollect;

    private CommentVo commentVo;

    /**
     * 报名人数
     */
    private Long applyCount;
}
