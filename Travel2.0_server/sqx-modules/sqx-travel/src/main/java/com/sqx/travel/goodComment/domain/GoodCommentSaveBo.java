package com.sqx.travel.goodComment.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Data
public class GoodCommentSaveBo {

    /**
     * 评论id
     */
    private Long commentId;

    /**
     * 用户id
     */
    private Long userId;
}
