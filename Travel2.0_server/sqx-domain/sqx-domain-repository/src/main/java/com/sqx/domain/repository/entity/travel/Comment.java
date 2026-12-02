package com.sqx.domain.repository.entity.travel;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * 
 * @TableName comment
 */
@TableName(value ="comment")
@Data
public class Comment implements Serializable {
    /**
     * 评论id
     */
    @TableId(value = "comment_id", type = IdType.AUTO)
    private Long commentId;

    /**
     * 父id
     */
    @TableField(value = "parent_id")
    private Long parentId;

    /**
     * 目标id
     */
    @TableField(value = "target_id")
    private Long targetId;

    /**
     * 目标类型 1动态 2旅游信息
     */
    @TableField(value = "target_type")
    private Integer targetType;

    /**
     * 被回复人
     */
    @TableField(value = "by_user_id")
    private Long byUserId;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 内容id
     */
    @TableField(value = "content")
    private String content;

    /**
     * 时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 
     */
    @TableField(value = "good_num")
    private Integer goodNum;

    /**
     * 评论图片，支持多个，逗号分隔
     */
    @TableField(value = "content_img")
    private String contentImg;

    /**
     * 
     */
    @TableField(value = "user_id_str")
    private String userIdStr;

    /**
     * 是否删除 1是
     */
    @TableField(value = "deleted")
    private Integer deleted;

    /**
     * 是否置顶 1是 2否
     */
    @TableField(value = "is_recommend")
    private Integer isRecommend;

    /**
     * 评价星级（评论旅游信息时使用）
     */
    private Integer starNum;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}