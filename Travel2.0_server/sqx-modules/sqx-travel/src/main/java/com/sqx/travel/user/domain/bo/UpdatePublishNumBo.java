package com.sqx.travel.user.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/12/19
 */
@Data
public class UpdatePublishNumBo {

    @Schema(description = "1=增加 2=减少")
    private Integer operate;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "数量")
    private Integer num;
}
