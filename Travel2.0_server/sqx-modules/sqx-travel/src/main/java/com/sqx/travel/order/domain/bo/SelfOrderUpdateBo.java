package com.sqx.travel.order.domain.bo;

import com.sqx.domain.repository.entity.travel.TravelApplyInfo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Data
public class SelfOrderUpdateBo {
    /**
     * 订单id
     */
    private Long orderId;

    /**
     * 报名人信息
     */
    private List<TravelApplyInfo> travelApplyInfoList;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 手机号
     */
    @ApiModelProperty("用户手机号")
    private String mobile;
}
