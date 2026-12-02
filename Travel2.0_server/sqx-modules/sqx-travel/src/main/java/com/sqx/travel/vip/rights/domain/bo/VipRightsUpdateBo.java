package com.sqx.travel.vip.rights.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 16:56:11
 */
@Data
public class VipRightsUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "图标")
    private String img;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "排序")
    private Integer sort;
}
