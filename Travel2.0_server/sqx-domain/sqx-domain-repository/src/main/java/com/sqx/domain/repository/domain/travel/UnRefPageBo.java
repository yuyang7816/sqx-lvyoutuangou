package com.sqx.domain.repository.domain.travel;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/12/8
 */
@Data
public class UnRefPageBo extends PageParam {

    @Schema(description = "首页位置ID")
    private Long indexPositionId;
}
