package com.sqx.travel.coupon.domain.bo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2024/8/13
 */
@Data
public class CouponSaveBo {
    /**
     * 优惠券名称
     */
    @NotBlank(message = "请输入优惠券名称")
    private String couponName;

    /**
     * 优惠券图片
     */
    @NotBlank(message = "请上传优惠券图片")
    private String couponPicture;

    /**
     * 有效期天数
     */
    @NotBlank(message = "请输入有效期天数")
    private String validDays;

    /**
     * 优惠券可使用订单最低金额
     */
    @NotNull(message = "请输入优惠券可使用订单最低金额")
    private BigDecimal minMoney;

    /**
     * 优惠券抵扣金额
     */
    @NotNull(message = "请输入优惠券抵扣金额")
    private BigDecimal money;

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
    @NotNull(message = "请输入优惠券数量")
    private Integer couponNum;
}
