package com.sqx.domain.repository.entity.travel;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Data;

/**
 * 
 * @TableName tb_coupon
 */
@TableName(value ="tb_coupon")
@Data
public class TbCoupon implements Serializable {
    /**
     * 
     */
    @TableId(value = "coupon_id", type = IdType.AUTO)
    private Long couponId;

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
     * 有效期天数
     */
    @TableField(value = "valid_days")
    private String validDays;

    /**
     * 优惠券可使用订单最低金额
     */
    @TableField(value = "min_money")
    private BigDecimal minMoney;

    /**
     * 优惠券抵扣金额
     */
    @TableField(value = "money")
    private BigDecimal money;

    /**
     * 是否删除 0未删除 -1已删除
     */
    @TableField(value = "delete_flag")
    private Integer deleteFlag;

    /**
     * 是否启用 0未启用 1已启用
     */
    @TableField(value = "is_enable")
    private Integer isEnable;

    /**
     * 优惠券类型 0全部可用
     */
    @TableField(value = "coupon_type")
    private Integer couponType;

    /**
     * 最多领取或购买数量(0为不限制数量)
     */
    @TableField(value = "max_receive")
    private Integer maxReceive;

    /**
     * 优惠券数量
     */
    @TableField(value = "coupon_num")
    private Integer couponNum;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}