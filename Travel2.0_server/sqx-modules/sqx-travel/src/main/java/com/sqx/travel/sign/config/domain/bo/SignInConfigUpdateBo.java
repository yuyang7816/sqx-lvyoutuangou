package com.sqx.travel.sign.config.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:55:57
 */
@Data
public class SignInConfigUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "签到天数")
    private Integer days;

    @Schema(description = "签到奖励数")
    private Integer reward;

    @Schema(description = "排序")
    private Integer sort;
}
