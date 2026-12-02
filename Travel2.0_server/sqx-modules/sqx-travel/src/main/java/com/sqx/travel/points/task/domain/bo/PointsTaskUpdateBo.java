package com.sqx.travel.points.task.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:10:36
 */
@Data
public class PointsTaskUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "描述")
    private String description;

    @Schema(description = "任务唯一标识")
    private String code;

    @Schema(description = "积分奖励")
    private Integer reward;

    @Schema(description = "类型 1:每日任务 2:一次性任务")
    private Integer type;
}
