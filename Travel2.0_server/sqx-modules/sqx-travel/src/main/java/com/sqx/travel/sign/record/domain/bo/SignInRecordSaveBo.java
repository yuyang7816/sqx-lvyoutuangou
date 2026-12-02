package com.sqx.travel.sign.record.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:57:09
 */
@Data
public class SignInRecordSaveBo {
    @Schema(description = "用户id", hidden = true)
    private Long userId;

}
