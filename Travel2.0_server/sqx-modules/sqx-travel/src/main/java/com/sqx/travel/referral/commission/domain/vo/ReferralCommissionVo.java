package com.sqx.travel.referral.commission.domain.vo;

import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.travel.SelfOrder;
import com.sqx.travel.referral.commission.domain.entity.ReferralCommission;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-04 14:44:40
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ReferralCommissionVo extends ReferralCommission {

    @Schema(description = "订单信息")
    private SelfOrder order;

    @Schema(description = "用户信息")
    private UserEntity userEntity;
}
