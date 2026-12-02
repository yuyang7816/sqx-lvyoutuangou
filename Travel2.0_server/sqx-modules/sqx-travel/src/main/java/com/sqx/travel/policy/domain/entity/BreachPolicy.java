package com.sqx.travel.policy.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 违约规则
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-18 16:07:54
 */
@Getter
@Setter
@TableName("breach_policy")
@Schema(name = "BreachPolicy", description = "违约规则")
public class BreachPolicy implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "天数")
    @TableField("days")
    private Integer days;

    @Schema(description = "时间")
    @JsonFormat(pattern = "HH:mm:ss")
    @TableField("times")
    private LocalTime times;

    @Schema(description = "1=之前 2=之后")
    @TableField("rule")
    private Integer rule;

    @Schema(description = "违约金(0.1=10%)")
    @TableField("amount")
    private BigDecimal amount;

    @Schema(description = "1=用户 2=商家")
    @TableField("type")
    private Integer type;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
