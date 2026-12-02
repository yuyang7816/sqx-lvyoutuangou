package com.sqx.travel.position.index.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-24 13:29:10
 */
@Data
public class IndexPositionUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "父id")
    private Long parentId;

    @Schema(description = "位置标识")
    private Integer code;

    @Schema(description = "位置名称")
    private String name;

    @Schema(description = "位置简介")
    private String description;

    @Schema(description = "图片")
    private String pic;
}
