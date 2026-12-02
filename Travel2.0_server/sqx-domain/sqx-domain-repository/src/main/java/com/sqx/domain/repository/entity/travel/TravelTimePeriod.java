package com.sqx.domain.repository.entity.travel;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * 旅游时间段
 * @TableName travel_time_period
 */
@TableName(value ="travel_time_period")
@Data
public class TravelTimePeriod implements Serializable {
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
     * 起始时间
     */
    @TableField(value = "start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @TableField(value = "end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    /**
     * 状态 1正常 2禁用 3成团人数已满 4已取消
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 详情图，支持多个，以逗号分隔
     */
    @TableField(value = "detail_chart")
    private String detailChart;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}