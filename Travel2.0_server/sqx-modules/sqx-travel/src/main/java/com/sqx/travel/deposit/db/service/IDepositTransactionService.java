package com.sqx.travel.deposit.db.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.travel.deposit.domain.bo.DepositTransactionPageBo;
import com.sqx.travel.deposit.domain.entity.DepositTransaction;
import com.sqx.travel.deposit.domain.vo.DepositTransactionVo;

import java.math.BigDecimal;

/**
 * <p>
 * 保证金交易明细 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-19 10:37:52
 */
public interface IDepositTransactionService extends IService<DepositTransaction> {

    IPage<DepositTransactionVo> pageInfo(Page<DepositTransaction> initPage, DepositTransactionPageBo depositTransactionPageBo);

    /**
     * 缴纳保证金明细
     * @param userId 用户ID
     * @param amount 金额
     */
    void saveDeposit(Long userId, BigDecimal amount);

    /**
     * 扣除保证金明细
     * @param userId 用户ID
     * @param amount 金额
     * @param orderNum 订单号
     */
    void saveDecrDeposit(Long userId, BigDecimal amount, String orderNum);
}
