package com.sqx.travel.publication.config.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-18 10:35:20
 */
@Data
public class PublicationConfigUpdateBo {

    @Schema(description = "id")
    private Long id;
    @Schema(description = "次数")
    private Integer num;
    @Schema(description = "价格")
    private BigDecimal price;
    @Schema(description = "排序")
    private Integer sort;
}
