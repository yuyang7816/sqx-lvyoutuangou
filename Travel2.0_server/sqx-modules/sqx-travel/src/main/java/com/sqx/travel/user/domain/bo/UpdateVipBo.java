package com.sqx.travel.user.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/12/24
 */
@Data
public class UpdateVipBo {

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "操作 1=赠送 2=取消")
    private Integer operate;

    @Schema(description = "赠送天数")
    private Integer days;
}
