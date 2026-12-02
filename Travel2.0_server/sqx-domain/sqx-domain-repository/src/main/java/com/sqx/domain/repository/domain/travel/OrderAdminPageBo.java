package com.sqx.domain.repository.domain.travel;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2025/12/8
 */
@Data
public class OrderAdminPageBo extends PageParam {

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "用户姓名")
    private String userName;

    @Schema(description = "订单号")
    private String orderNum;

    @Schema(description = "企业名称")
    private String firmName;

    @Schema(description = "旅游名称")
    private String baseInfoName;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "用户手机号")
    private String phone;

    @Schema(description = "开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
}
