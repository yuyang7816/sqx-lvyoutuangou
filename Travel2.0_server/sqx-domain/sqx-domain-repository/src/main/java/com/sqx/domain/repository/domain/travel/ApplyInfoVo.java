package com.sqx.domain.repository.domain.travel;

import com.sqx.domain.repository.entity.travel.TravelApplyInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/10/17
 */
@Data
public class ApplyInfoVo extends TravelApplyInfo {

    @Schema(description = "旅游标题")
    private String title;

    @Schema(description = "订单号")
    private String orderNum;

    @Schema(description = "手机号")
    private String phone;
}
