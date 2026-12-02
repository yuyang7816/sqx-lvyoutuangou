package com.sqx.domain.repository.domain.travel;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/12/18
 */
@Data
public class BaseInfoApplyListBo extends PageParam {

    @Schema(description = "旅游信息ID")
    @NotNull(message = "旅游信息ID不能为空")
    private Long baseInfoId;

    @Schema(description = "订单编号")
    private String orderNum;

    @Schema(description = "订单状态")
    private Integer orderStatus;

    @Schema(description = "旅游时间段ID")
    private Long timePeriodId;

    @Schema(description = "报名人姓名")
    private String applyName;

    @Schema(description = "报名人手机号")
    private String applyPhone;

    @Schema(description = "预订人姓名")
    private String userName;

    @Schema(description = "预订人手机号")
    private String phone;

    @Schema(description = "是否评价 1=未评价 2=已评价")
    private Integer isComment;
}
