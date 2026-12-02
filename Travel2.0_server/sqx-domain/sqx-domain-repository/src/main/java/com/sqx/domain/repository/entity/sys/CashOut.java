package com.sqx.domain.repository.entity.sys;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * 
 * @TableName cash_out
 */
@TableName(value ="cash_out")
@Data
public class CashOut implements Serializable {
    /**
     * 申请提现id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 提现金额
     */
    @TableField(value = "amount")
    private BigDecimal amount;

    /**
     * 是否转账
     */
    @TableField(value = "out_flag")
    private Boolean outFlag;

    /**
     * 转账时间
     */
    @TableField(value = "out_time")
    private String outTime;

    /**
     * 订单编号
     */
    @TableField(value = "order_no")
    private String orderNo;

    /**
     * 状态 0待转账 1成功 -1退款
     */
    @TableField(value = "state")
    private Integer state;

    /**
     * 退款原因
     */
    @TableField(value = "refund")
    private String refund;

    /**
     * 提现方式 1支付宝 2微信
     */
    @TableField(value = "classify")
    private Integer classify;

    /**
     * 微信图片
     */
    @TableField(value = "wx_img")
    private String wxImg;

    /**
     * 申请时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}