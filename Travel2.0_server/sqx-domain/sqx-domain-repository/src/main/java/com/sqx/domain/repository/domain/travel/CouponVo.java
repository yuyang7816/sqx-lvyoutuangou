package com.sqx.domain.repository.domain.travel;

import com.sqx.domain.repository.entity.travel.TbCoupon;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/11/27
 */
@Data
public class CouponVo extends TbCoupon {

    @Schema(description = "是否已领取")
    private Boolean isReceive;
}
