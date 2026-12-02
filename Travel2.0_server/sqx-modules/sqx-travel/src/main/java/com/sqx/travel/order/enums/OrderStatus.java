package com.sqx.travel.order.enums;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2024/8/7
 */
public enum OrderStatus {

    /**
     * 订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价）
     */
    WAIT(1, "待付款"),
    PAYED(2, "已付款"),
    SHIPPED(3, "已发货"),
    RECEIVED(4, "已收货"),
    CANCEL(5, "已取消"),
    BEING_REFUND(6, "退款中"),
    REFUNDED(7, "已退款"),
    REFUSE_REFUND(8, "拒绝退款"),
    GROUPING(9, "拼团中"),
    EVALUATED(10, "已评价"),
    VERIFY(11, "已核销"),
    TIMEOUT(12, "超时未支付"),
    ;

    private final Integer code;
    private final String desc;

    OrderStatus(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    // 根据 code 获取描述
    public static String getDescByCode(Integer code) {
        for (OrderStatus status : values()) {
            if (Objects.equals(status.code(), code)) {
                return status.desc();
            }
        }

        throw new IllegalArgumentException("错误的订单状态: " + code);
    }

    public static List<Integer> allStatus() {
        return Arrays.stream(OrderStatus.values())
                .map(e -> e.code)
                .collect(Collectors.toList());
    }

    public Integer code() {
        return code;
    }

    public String desc() {
        return desc;
    }
}
