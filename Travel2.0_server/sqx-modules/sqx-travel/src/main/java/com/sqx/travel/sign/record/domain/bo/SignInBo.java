package com.sqx.travel.sign.record.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/7/14
 */
@Data
public class SignInBo {

    @Schema(description = "签到用户id", hidden = true)
    private Long userId;
}
