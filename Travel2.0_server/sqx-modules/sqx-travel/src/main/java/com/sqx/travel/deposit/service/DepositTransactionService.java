package com.sqx.travel.deposit.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.deposit.domain.bo.DepositTransactionInfoBo;
import com.sqx.travel.deposit.domain.bo.DepositTransactionPageBo;
import com.sqx.travel.deposit.domain.bo.DepositTransactionSaveBo;
import com.sqx.travel.deposit.domain.bo.DepositTransactionUpdateBo;
import com.sqx.travel.deposit.domain.vo.DepositTransactionVo;

/**
 * 保证金交易明细 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-19 10:37:52
 */
public interface DepositTransactionService {

    void saveInfo(DepositTransactionSaveBo depositTransactionSaveBo);

    IPage<DepositTransactionVo> pageInfo(DepositTransactionPageBo depositTransactionPageBo);

    DepositTransactionVo info(DepositTransactionInfoBo depositTransactionInfoBo);

    void updateInfo(DepositTransactionUpdateBo depositTransactionUpdateBo);

    void delete(DepositTransactionInfoBo depositTransactionInfoBo);
}
