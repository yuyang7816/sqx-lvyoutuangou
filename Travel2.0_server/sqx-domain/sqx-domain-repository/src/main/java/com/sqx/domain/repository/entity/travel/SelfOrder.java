package com.sqx.domain.repository.entity.travel;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 
 * @TableName self_order
 */
@TableName(value ="self_order")
@Data
public class SelfOrder implements Serializable {
    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 收货人
     */
    @TableField(value = "consignee")
    private String consignee;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 订单备注
     */
    @TableField(value = "descrition")
    private String descrition;

    /**
     * 详细地址
     */
    @TableField(value = "detail")
    private String detail;

    /**
     * 商品图片
     */
    @TableField(value = "img")
    private String img;

    /**
     * 电话
     */
    @TableField(value = "mobile")
    private String mobile;

    /**
     * 商品个数
     */
    @TableField(value = "number")
    private Integer number;

    /**
     * 订单号
     */
    @TableField(value = "order_num")
    private String orderNum;

    /**
     * 支付金额
     */
    @TableField(value = "pay_money")
    private BigDecimal payMoney;

    /**
     * 应付金额
     */
    private BigDecimal payableAmount;

    /**
     * 价格
     */
    @TableField(value = "price")
    private BigDecimal price;

    /**
     * 订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价）
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 标题
     */
    @TableField(value = "title")
    private String title;

    /**
     * 类型
     */
    @TableField(value = "type")
    private String type;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 完成时间
     */
    @TableField(value = "finish_time")
    private String finishTime;

    /**
     * 支付时间
     */
    @TableField(value = "pay_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime payTime;

    /**
     * 支付方式（1app微信 2微信公众号 3微信小程序 4app支付宝 5H5支付宝 6零钱）
     */
    @TableField(value = "pay_way")
    private Integer payWay;

    /**
     * 用户优惠券id
     */
    @TableField(value = "user_coupons_id")
    private Long userCouponsId;

    /**
     * 订单佣金
     */
    @TableField(value = "commission_price")
    private BigDecimal commissionPrice;

    /**
     * 会员邀请码id
     */
    @TableField(value = "relation_id")
    private String relationId;

    /**
     * 省市区
     */
    @TableField(value = "provinces")
    private String provinces;

    /**
     * 退款理由
     */
    @TableField(value = "refund")
    private String refund;

    /**
     * 商品id
     */
    @TableField(value = "goods_id")
    private Long goodsId;

    /**
     * 旅游时间段id
     */
    @ApiModelProperty(value = "旅游时间段id")
    private Long timePeriodId;

    /**
     * 是否可以退款（2不可退款）
     */
    @TableField(value = "is_refund")
    private Integer isRefund;

    /**
     * 拒绝退款理由
     */
    @TableField(value = "refused_refund")
    private String refusedRefund;

    /**
     * 优惠券金额
     */
    @TableField(value = "coupon_money")
    private BigDecimal couponMoney;

    /**
     * 商品sku信息
     */
    @TableField(value = "detail_json")
    private String detailJson;

    /**
     * 拼团商品Id
     */
    @TableField(value = "group_id")
    private Long groupId;

    /**
     * 加入拼团团体id
     */
    @TableField(value = "group_pink_id")
    private Long groupPinkId;

    /**
     * 商户id
     */
    @TableField(value = "merchant_id")
    private Long merchantId;

    /**
     * 订单类型（1普通订单 2拼团 3秒杀）
     */
    @TableField(value = "order_type")
    private Integer orderType;

    /**
     * 支付单号
     */
    @TableField(value = "pay_num")
    private String payNum;

    /**
     * 会员价格
     */
    @TableField(value = "member_price")
    private BigDecimal memberPrice;

    /**
     * 
     */
    @TableField(value = "is_cart")
    private Integer isCart;

    /**
     * 支付宝支付订单号
     */
    private String tradeNo;

    /**
     * 支付单号
     */
    private String payNo;

    /**
     * 订单秘钥 付款后即可生成
     */
    private String secretKey;

    /**
     * 订单二维码
     */
    private String qrCode;

    @Schema(description = "结算状态")
    private Integer verifyStatus;

    @Schema(description = "核销时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime verifyTime;

    @Schema(description = "结算时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime settlementTime;

    @Schema(description = "积分数量")
    private Integer points;

    @Schema(description = "是否评价 1=未评价 2=已评价")
    private Integer isComment;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}