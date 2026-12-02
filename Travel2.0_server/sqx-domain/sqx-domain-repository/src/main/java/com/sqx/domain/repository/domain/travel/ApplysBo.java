package com.sqx.domain.repository.domain.travel;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/10/17
 */
@Data
public class ApplysBo extends PageParam {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "旅游名称")
    private String title;

    @Schema(description = "订单编号")
    private String orderNum;
}
