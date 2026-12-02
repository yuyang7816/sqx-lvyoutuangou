package com.sqx.domain.repository.domain.travel;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/10/17
 */
@Data
public class PagePayBo {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "支付平台 1微信 2支付宝 5余额")
    private Integer platform;

    @Schema(description = "0待支付 1支付成功 2失败")
    private Integer state;
}
