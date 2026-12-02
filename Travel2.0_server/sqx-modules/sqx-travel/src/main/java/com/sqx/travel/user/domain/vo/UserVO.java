package com.sqx.travel.user.domain.vo;

import com.sqx.domain.repository.entity.app.UserEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/7/16
 */
@Data
public class UserVO extends UserEntity {

    @Schema(description = "是否拥有企业")
    private Boolean hasFirm;

    @Schema(description = "关注数")
    private Long followNum;

    @Schema(description = "粉丝数")
    private Long fansNum;

    @Schema(description = "获赞数")
    private Long likeNum;

    @Schema(description = "是否关注")
    private Boolean hasFollow;

    @Schema(description = "待结算金额")
    private BigDecimal waitSettleAmount;

    @Schema(description = "支付宝提现账号")
    private String aliAccount;

    @Schema(description = "微信提现账号")
    private String wxAccount;

    @Schema(description = "佣金")
    private BigDecimal commission = BigDecimal.ZERO;
}
