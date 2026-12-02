package com.sqx.travel.points.task.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 积分任务
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:10:36
 */
@Getter
@Setter
@TableName("points_task")
@Schema(name = "PointsTask", description = "积分任务")
public class PointsTask implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "名称")
    @TableField("name")
    private String name;

    @Schema(description = "描述")
    @TableField("description")
    private String description;

    @Schema(description = "任务唯一标识")
    private String code;

    @Schema(description = "积分奖励")
    @TableField("reward")
    private Integer reward;

    @Schema(description = "类型 1:每日任务 2:一次性任务")
    @TableField("type")
    private Integer type;

    @Schema(description = "任务状态 1:启动 2:禁用")
    @TableField("status")
    private Integer status;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
