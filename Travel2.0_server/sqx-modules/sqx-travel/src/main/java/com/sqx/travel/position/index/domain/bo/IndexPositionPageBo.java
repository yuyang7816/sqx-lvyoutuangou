package com.sqx.travel.position.index.domain.bo;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-24 13:29:10
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class IndexPositionPageBo extends PageParam {

    @Schema(description = "位置code")
    private Integer code;

    @Schema(description = "父id")
    private Long parentId;
}