package com.sqx.travel.firm.domain.bo;

import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/9
 */
@Data
public class FirmUpdateStatusBo {

    /**
     * 企业id
     */
    private Long firmId;

    /**
     * 企业状态: 1正常 2禁用 3待审核
     */
    private Integer status;
}
