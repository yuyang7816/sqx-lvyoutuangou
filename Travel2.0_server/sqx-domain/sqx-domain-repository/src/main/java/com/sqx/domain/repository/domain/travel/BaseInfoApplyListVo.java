package com.sqx.domain.repository.domain.travel;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.domain.repository.entity.travel.TravelApplyInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author chengming
 * @since 2025/12/18
 */
@Data
public class BaseInfoApplyListVo {

    @Schema(description = "订单编号")
    private String orderNum;

    @Schema(description = "订单金额")
    private BigDecimal amount;

    @Schema(description = "预定人姓名")
    private String consignee;

    @Schema(description = "预定人手机号")
    private String mobile;

    @Schema(description = "开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    @Schema(description = "订单状态")
    private Integer orderStatus;

    @Schema(description = "旅游标题")
    private String title;

    @Schema(description = "订单ID")
    private Long orderId;

    @Schema(description = "报名信息")
    private List<ApplyInfo> applyInfos;

    @Data
    public static class ApplyInfo extends TravelApplyInfo {
        @Schema(description = "开始时间")
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        private LocalDateTime startTime;

        @Schema(description = "结束时间")
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        private LocalDateTime endTime;

        @Schema(description = "头像")
        private String avatar;

        @Schema(description = "手机号")
        private String phone;

        @Schema(description = "性别")
        private String sex;

        @Schema(description = "订单编号")
        private String orderNum;

        @Schema(description = "订单状态")
        private Integer orderStatus;

        @Schema(description = "预定人姓名")
        private String consignee;

        @Schema(description = "预定人手机号")
        private String mobile;

        @Schema(description = "订单金额")
        private BigDecimal amount;

        @Schema(description = "旅游标题")
        private String title;

        @Schema(description = "订单ID")
        private Long orderId;
    }
}
