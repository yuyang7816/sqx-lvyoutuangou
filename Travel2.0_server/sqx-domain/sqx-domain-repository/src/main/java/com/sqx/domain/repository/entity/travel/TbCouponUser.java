package com.sqx.domain.repository.entity.travel;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * 
 * @TableName tb_coupon_user
 */
@TableName(value ="tb_coupon_user")
@Data
public class TbCouponUser implements Serializable {
    /**
     * 
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 优惠券名称
     */
    @TableField(value = "coupon_name")
    private String couponName;

    /**
     * 优惠券图片
     */
    @TableField(value = "coupon_picture")
    private String couponPicture;

    /**
     * 优惠券领取时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 优惠券使用时间
     */
    @TableField(value = "employ_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime employTime;

    /**
     * 优惠券过期时间
     */
    @TableField(value = "expiration_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime expirationTime;

    /**
     * 优惠券可使用订单最低金额
     */
    @TableField(value = "min_money")
    private BigDecimal minMoney;

    /**
     * 优惠券金额
     */
    @TableField(value = "money")
    private BigDecimal money;

    /**
     * 优惠券状态 0正常  1已使用  2已失效
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 有效天数
     */
    @TableField(value = "valid_days")
    private String validDays;

    /**
     * 绑定的优惠券id
     */
    @TableField(value = "coupon_id")
    private Long couponId;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}