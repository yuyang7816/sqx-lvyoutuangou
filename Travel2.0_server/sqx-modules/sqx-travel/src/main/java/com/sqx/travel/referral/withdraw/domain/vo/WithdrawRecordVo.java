package com.sqx.travel.referral.withdraw.domain.vo;

import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.travel.referral.withdraw.domain.entity.WithdrawRecord;
import com.sqx.travel.referral.withdraw.domain.entity.WithdrawalAccount;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-05 10:10:32
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class WithdrawRecordVo extends WithdrawRecord {

    @Schema(description = "用户信息")
    private UserEntity userEntity;

    @Schema(description = "提现账户信息")
    private WithdrawalAccount withdrawalAccount;
}
