package com.sqx.travel.firm.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/9
 */
@Data
public class FirmExamineBo {

    /**
     * 企业id
     */
    private Long firmId;

    /**
     * 审核状态：1通过 2未通过
     */
    private Integer status;

    @Schema(description = "审核理由")
    private String reason;
}
