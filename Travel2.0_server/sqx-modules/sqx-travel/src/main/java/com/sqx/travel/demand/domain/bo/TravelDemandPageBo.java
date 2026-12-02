package com.sqx.travel.demand.domain.bo;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 15:48:42
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class TravelDemandPageBo extends PageParam {

    @Schema(description = "用户id", hidden = true)
    private Long userId;

    @Schema(description = "用户姓名")
    private String userName;

    @Schema(description = "手机号")
    private String phone;
}
