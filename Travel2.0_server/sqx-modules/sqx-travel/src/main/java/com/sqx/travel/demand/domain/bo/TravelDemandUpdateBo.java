package com.sqx.travel.demand.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 15:48:42
 */
@Data
public class TravelDemandUpdateBo {

    @Schema(description = "id")
    private Long id;
    @Schema(description = "用户id")
    private Long userId;
    @Schema(description = "姓名")
    private String username;
    @Schema(description = "联系电话")
    private String phone;
    @Schema(description = "人数")
    private Integer num;

    @Schema(description = "开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    @Schema(description = "目的地需求")
    private String content;
}
