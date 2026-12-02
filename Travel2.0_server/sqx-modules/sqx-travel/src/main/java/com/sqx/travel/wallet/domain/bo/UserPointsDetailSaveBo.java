package com.sqx.travel.wallet.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-17 17:46:26
 */
@Data
public class UserPointsDetailSaveBo {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "积分")
    private Integer points;

    @Schema(description = "类型 1: 增加 2: 减少")
    private Boolean type;

}
