package com.sqx.domain.repository.entity.travel;

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * 我的收藏

 * @TableName travel_collect
 */
@TableName(value ="travel_collect")
@Data
public class TravelCollect implements Serializable {
    /**
     * 收藏id
     */
    @TableId(value = "collect_id", type = IdType.AUTO)
    private Long collectId;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 收藏对象id
     */
    @TableField(value = "target_id")
    private Long targetId;

    /**
     * 收藏类型  1团游收藏
     */
    @TableField(value = "collect_type")
    private Integer collectType;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}