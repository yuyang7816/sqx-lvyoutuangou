package com.sqx.travel.area.country.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotNull;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 14:23:27
 */
@Data
public class CountryAreaInfoBo {

    @Schema(description = "主键ID")
    @NotNull(message = "id不能为空")
    private Long id;

}
