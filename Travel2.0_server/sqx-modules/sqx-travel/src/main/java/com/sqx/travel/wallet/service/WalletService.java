package com.sqx.travel.wallet.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.PagePayBo;
import com.sqx.domain.repository.entity.travel.CashOutAccount;
import com.sqx.travel.wallet.domain.bo.*;
import com.sqx.travel.wallet.domain.vo.UserPointsDetailVo;

import java.util.List;


/**
 * @author chengming
 * @since 2024/7/23
 */
public interface WalletService {
    Result info(Long userId);

    Result detail(Integer page, Integer limit, UserMoneyDetailsBo userMoneyDetailsBo);

    Result saveCashOutAccount(CashOutAccountSaveBo withdrawalAccountBo);

    Result cashOut(CashOutBo cashOutBo);

    Result confirmCashOut(Long cashOutId, Integer status, String reason);

    Result collectMoney(CollectMoneyBo collectMoneyBo);

    Result paymentQrCode(PaymentQrCodeBo paymentQrCodeBo);

    Result cashOutRecord(Integer page, Integer limit, Long userId);

    Result topUp(TopUpBo topUpBo);

    List<CashOutAccount> account(Long userId);

    void updateCashOutAccount(UpdateCashOutAccountBO updateCashOutAccountBO);

    void deleteCashOutAccount(DeleteCashOutAccountBO deleteCashOutAccountBO);

    IPage<UserPointsDetailVo> userPointsPage(UserPointsDetailPageBo userPointsDetailPageBo);

    Result cashOutList(Integer page, Integer limit, String userName, String phone, Integer state, Long userId, String startTime, String endTime, Integer classify);

    Result pagePay(Integer page, Integer limit, PagePayBo pagePayBo);

    void updateUserMoney(UpdateUserMoneyBo updateUserMoneyBo);
}
