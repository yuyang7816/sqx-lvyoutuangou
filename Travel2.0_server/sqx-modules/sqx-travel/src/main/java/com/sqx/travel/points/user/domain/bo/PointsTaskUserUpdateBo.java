package com.sqx.travel.points.user.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:11:01
 */
@Data
public class PointsTaskUserUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "用户id")
    private Long useId;

    @Schema(description = "积分任务id")
    private Long taskId;

    @Schema(description = "获得的积分")
    private Integer reward;
}
