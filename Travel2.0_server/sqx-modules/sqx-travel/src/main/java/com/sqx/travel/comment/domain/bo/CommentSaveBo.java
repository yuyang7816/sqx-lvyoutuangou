package com.sqx.travel.comment.domain.bo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Data
public class CommentSaveBo {
    /**
     * 父id
     */
    private Long parentId;

    /**
     * 动态id
     */
    private Long targetId;

    /**
     * 目标类型 1动态 2旅游信息
     */
    private Integer targetType;

    /**
     * 被回复人
     */
    private Long byUserId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 内容
     */
    @NotBlank(message = "不能发布空白评论")
    private String content;

    /**
     * 评论图片，支持多个，逗号分隔
     */
    private String contentImg;

    /**
     * 评价星级（评论旅游信息时使用）
     */
    private Integer starNum;
}
