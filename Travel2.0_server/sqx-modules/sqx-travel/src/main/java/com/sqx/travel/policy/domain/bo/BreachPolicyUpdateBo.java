package com.sqx.travel.policy.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-18 16:07:54
 */
@Data
public class BreachPolicyUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "天数")
    private Integer days;

    @Schema(description = "时间")
    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime times;

    @Schema(description = "1=之前 2=之后")
    private Integer rule;

    @Schema(description = "违约金(0.1=10%)")
    private BigDecimal amount;

    @Schema(description = "1=用户 2=商家")
    private Integer type;
}
