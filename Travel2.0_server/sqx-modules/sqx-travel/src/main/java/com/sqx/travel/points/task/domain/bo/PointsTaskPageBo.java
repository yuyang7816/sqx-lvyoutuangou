package com.sqx.travel.points.task.domain.bo;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:10:36
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PointsTaskPageBo extends PageParam {

    @Schema(description = "用户id", hidden = true)
    private Long userId;
}
