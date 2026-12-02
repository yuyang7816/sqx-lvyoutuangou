package com.sqx.travel.coupon.domain.bo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2024/8/13
 */
@Data
public class CouponUpdateBo {
    /**
     * 优惠券Id
     */
    private Long couponId;

    /**
     * 优惠券名称
     */
    private String couponName;

    /**
     * 优惠券图片
     */
    private String couponPicture;

    /**
     * 有效期天数
     */
    private String validDays;

    /**
     * 优惠券可使用订单最低金额
     */
    private BigDecimal minMoney;

    /**
     * 优惠券抵扣金额
     */
    private BigDecimal money;

    /**
     * 是否删除 0未删除 -1已删除
     */
    private Integer deleteFlag;

    /**
     * 是否启用 0未启用 1已启用
     */
    private Integer isEnable;

    /**
     * 优惠券类型 0全部可用
     */
    private Integer couponType;

    /**
     * 最多领取或购买数量(0为不限制数量)
     */
    private Integer maxReceive;

    /**
     * 优惠券数量
     */
    private Integer couponNum;
}
