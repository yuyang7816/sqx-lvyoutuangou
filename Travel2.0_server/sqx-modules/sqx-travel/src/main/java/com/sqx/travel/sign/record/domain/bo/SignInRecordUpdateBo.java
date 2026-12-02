package com.sqx.travel.sign.record.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:57:09
 */
@Data
public class SignInRecordUpdateBo {

    @Schema(description = "记录id")
    private Long id;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "签到日期")
    private LocalDate signTime;

    @Schema(description = "用户连续签到天数")
    private Integer consecutiveDays;
}
