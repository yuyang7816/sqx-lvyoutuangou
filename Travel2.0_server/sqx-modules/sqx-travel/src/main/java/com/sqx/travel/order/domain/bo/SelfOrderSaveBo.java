package com.sqx.travel.order.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.domain.repository.entity.travel.TravelApplyInfo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Data
public class SelfOrderSaveBo {
    /**
     * 收货人
     */
    @ApiModelProperty(value = "收货人")
    private String consignee;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 订单备注
     */
    @ApiModelProperty(value = "订单备注")
    private String descrition;

    /**
     * 详细地址
     */
    @ApiModelProperty(value = "详细地址")
    private String detail;

    /**
     * 商品图片
     */
    @ApiModelProperty(value = "商品图片")
    private String img;

    /**
     * 电话
     */
    @ApiModelProperty(value = "电话")
    private String mobile;

    /**
     * 商品个数
     */
    @ApiModelProperty(value = "商品个数")
    private Integer number;

    /**
     * 订单号
     */
    @ApiModelProperty(value = "订单号")
    private String orderNum;

    /**
     * 支付金额
     */
    @ApiModelProperty(value = "支付金额")
    private BigDecimal payMoney;

    /**
     * 价格
     */
    @ApiModelProperty(value = "价格")
    private BigDecimal price;

    /**
     * 标题
     */
    @ApiModelProperty(value = "标题")
    private String title;

    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户id")
    private Long userId;

    /**
     * 支付方式（1app微信 2微信公众号 3微信小程序 4app支付宝 5H5支付宝 6零钱）
     */
    @ApiModelProperty(value = "支付方式（1app微信 2微信公众号 3微信小程序 4app支付宝 5H5支付宝 6零钱）")
    private Integer payWay;

    /**
     * 用户优惠券id
     */
    @ApiModelProperty(value = "用户优惠券id")
    private Long userCouponsId;

    /**
     * 商品id（团游信息id）
     */
    @ApiModelProperty(value = "商品id（团游信息id）")
    private Long goodsId;

    /**
     * 旅游时间段id
     */
    @ApiModelProperty(value = "旅游时间段id")
    private Long timePeriodId;

    /**
     * 优惠券金额
     */
    @ApiModelProperty(value = "优惠券金额")
    private Double couponMoney;

    /**
     * 订单类型（1普通订单 2拼团 3秒杀）
     */
    @ApiModelProperty(value = "订单类型（1普通订单 2拼团 3秒杀）")
    private Integer orderType;

    /**
     * 订单应付金额
     */
    @ApiModelProperty(value = "订单应付金额")
    private BigDecimal payableAmount;

    @ApiModelProperty(value = "积分数量")
    private Integer points;

    /**
     * 报名人列表
     */
    @ApiModelProperty(value = "报名人列表")
    private List<TravelApplyInfo> travelApplyInfoList;
}
