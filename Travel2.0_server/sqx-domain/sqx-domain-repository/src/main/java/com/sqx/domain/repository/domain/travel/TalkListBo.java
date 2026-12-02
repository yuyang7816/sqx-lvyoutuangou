package com.sqx.domain.repository.domain.travel;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/8
 */
@Data
public class TalkListBo {

    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("用户名称")
    private String userName;

    @ApiModelProperty("状态 1待审核 2已发布 3已下架")
    private Integer status;

    @ApiModelProperty("是否删除 0未删除 1已删除")
    private Integer deleted;

    @ApiModelProperty("城市")
    private String city;

    @ApiModelProperty("是否推荐 1推荐 2不推荐")
    private Integer isRecommend;

    @ApiModelProperty("团游id")
    private Long baseInfoId;
}
