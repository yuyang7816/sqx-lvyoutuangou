package com.sqx.travel.tour.domain.bo;

import com.sqx.travel.utils.SortField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2024/8/6
 */
@Data
public class TravelBaseInfoListBo {
    /**
     * 团游标题
     */
    private String title;

    /**
     * 团游标签，支持多个，以逗号分隔
     */
    private String tag;

    /**
     * 发布者id
     */
    private Long publisherId;

    /**
     * 城市
     */
    private String city;

    /**
     * 是否精选
     */
    private Integer choiceness;

    @Schema(description = "状态 1正常 2禁用")
    private Integer status;

    /**
     * 排序字段
     */
    private List<SortField> sortFields;
}
