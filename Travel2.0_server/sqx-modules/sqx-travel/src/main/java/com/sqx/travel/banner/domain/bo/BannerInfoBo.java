package com.sqx.travel.banner.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author sqx
 * @since 2025-05-16 13:49:04
 */
@Data
public class BannerInfoBo {
    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long id;

}
