package com.sqx.domain.repository.entity.travel;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * 
 * @TableName good_talk
 */
@TableName(value ="good_talk")
@Data
public class GoodTalk implements Serializable {
    /**
     * 点赞id
     */
    @TableId(value = "good_talk_id", type = IdType.AUTO)
    private Long goodTalkId;

    /**
     * 动态id
     */
    @TableField(value = "talk_id")
    private Long talkId;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}