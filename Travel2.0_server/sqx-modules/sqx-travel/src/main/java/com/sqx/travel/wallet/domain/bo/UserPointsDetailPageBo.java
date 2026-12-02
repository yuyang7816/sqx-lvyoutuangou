package com.sqx.travel.wallet.domain.bo;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-17 17:46:26
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserPointsDetailPageBo extends PageParam {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "类型 1: 增加 2: 减少")
    private Integer type;
}
