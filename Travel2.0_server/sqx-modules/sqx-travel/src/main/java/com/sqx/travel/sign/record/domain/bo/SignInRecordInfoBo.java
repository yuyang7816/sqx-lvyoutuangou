package com.sqx.travel.sign.record.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:57:09
 */
@Data
public class SignInRecordInfoBo {

    @Schema(description = "记录id")
    @NotNull(message = "id不能为空")
    private Long id;

}
