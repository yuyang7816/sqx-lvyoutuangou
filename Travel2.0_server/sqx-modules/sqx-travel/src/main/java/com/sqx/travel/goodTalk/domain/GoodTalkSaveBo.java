package com.sqx.travel.goodTalk.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Data
public class GoodTalkSaveBo {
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
}
