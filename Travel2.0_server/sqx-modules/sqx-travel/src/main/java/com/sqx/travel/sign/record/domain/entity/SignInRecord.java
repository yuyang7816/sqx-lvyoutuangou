package com.sqx.travel.sign.record.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 签到记录
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:57:09
 */
@Getter
@Setter
@TableName("sign_in_record")
@Schema(name = "SignInRecord", description = "签到记录")
public class SignInRecord implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "记录id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "用户id")
    @TableField("user_id")
    private Long userId;

    @Schema(description = "签到日期")
    @TableField("sign_time")
    private LocalDate signTime;

    @Schema(description = "用户连续签到天数")
    @TableField("consecutive_days")
    private Long consecutiveDays;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

}
