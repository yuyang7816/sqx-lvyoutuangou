package com.sqx.travel.collect.domain.bo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/8/9
 */
@Data
public class CollectSaveBo {

    /**
     * 收藏id
     */
    private Long collectId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 收藏对象id
     */
    private Long targetId;

    /**
     * 收藏类型  1团游收藏
     */
    private Integer collectType;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
}
