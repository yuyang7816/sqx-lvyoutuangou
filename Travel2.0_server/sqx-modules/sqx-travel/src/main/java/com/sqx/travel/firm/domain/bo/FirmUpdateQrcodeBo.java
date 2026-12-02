package com.sqx.travel.firm.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/11/27
 */
@Data
public class FirmUpdateQrcodeBo {

    @Schema(description = "企业ID")
    private Long firmId;

    @Schema(description = "企业群二维码")
    private String qrcode;
}
