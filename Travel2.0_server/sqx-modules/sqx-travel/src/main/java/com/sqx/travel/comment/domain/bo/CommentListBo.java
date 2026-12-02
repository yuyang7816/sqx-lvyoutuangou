package com.sqx.travel.comment.domain.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Data
public class CommentListBo {
    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("目标id")
    private Long targetId;

    @ApiModelProperty("目标类型 1动态 2旅游信息")
    private Long targetType;

    @ApiModelProperty("被回复用户id")
    private Long byUserId;

    @ApiModelProperty("评论状态")
    private Integer status;
}
