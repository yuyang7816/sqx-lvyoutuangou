package com.sqx.travel.area.china.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-25 10:31:16
 */
@Data
public class ChinaAreaInfoBo {

    @Schema(description = "")
    @NotNull(message = "id不能为空")
    private Integer id;

}
