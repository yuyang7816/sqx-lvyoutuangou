package com.sqx.domain.repository.domain.travel;

import com.sqx.domain.repository.entity.travel.TbCouponUser;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/9/23
 */
@Data
public class TbCouponUserVo extends TbCouponUser {

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "用户头像")
    private String avatar;
}
