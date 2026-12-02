package com.sqx.domain.repository.entity.travel;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 报名信息
 * @TableName travel_apply_info
 */
@TableName(value ="travel_apply_info")
@Data
public class TravelApplyInfo implements Serializable {
    /**
     * 报名id
     */
    @TableField(value = "apply_id")
    private Long applyId;

    /**
     * 关联订单号
     */
    @TableField(value = "order_id")
    private Long orderId;

    /**
     * 旅游基本信息id
     */
    @TableField(value = "base_info_id")
    private Long baseInfoId;

    /**
     * 旅游时间段id
     */
    private Long timePeriodId;

    /**
     * 用户姓名
     */
    @TableField(value = "user_name")
    private String userName;

    /**
     * 身份证号
     */
    @TableField(value = "id_card")
    private String idCard;

    @Schema(description = "预定用户ID")
    private Long userId;

    @Schema(description = "报名人手机号")
    private String phone;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}