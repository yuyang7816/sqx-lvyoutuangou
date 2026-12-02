package com.sqx.travel.deposit.domain.bo;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-19 10:37:52
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DepositTransactionPageBo extends PageParam {
    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "流向: 1=收入, 2=支出")
    private Integer direction;
}
