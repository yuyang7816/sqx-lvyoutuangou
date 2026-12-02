package com.sqx.travel.points.task.domain.vo;

import com.sqx.travel.points.task.domain.entity.PointsTask;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:10:36
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PointsTaskVo extends PointsTask {

    @Schema(description = "是否已完成")
    private Boolean completed;
}
