package com.sqx.travel.deposit.db.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.travel.deposit.db.mapper.DepositTransactionMapper;
import com.sqx.travel.deposit.db.service.IDepositTransactionService;
import com.sqx.travel.deposit.domain.bo.DepositTransactionPageBo;
import com.sqx.travel.deposit.domain.entity.DepositTransaction;
import com.sqx.travel.deposit.domain.vo.DepositTransactionVo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * <p>
 * 保证金交易明细 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-19 10:37:52
 */
@Service
public class IDepositTransactionServiceImpl extends ServiceImpl<DepositTransactionMapper, DepositTransaction> implements IDepositTransactionService {

    @Override
    public IPage<DepositTransactionVo> pageInfo(Page<DepositTransaction> initPage, DepositTransactionPageBo depositTransactionPageBo) {
        return this.baseMapper.pageInfo(initPage, depositTransactionPageBo);
    }

    @Override
    public void saveDeposit(Long userId, BigDecimal amount) {
        DepositTransaction depositTransaction = new DepositTransaction();
        depositTransaction.setUserId(userId);
        depositTransaction.setAmount(amount);
        depositTransaction.setDirection(1);
        depositTransaction.setTitle("缴纳保证金");
        depositTransaction.setDescription("缴纳保证金: " + amount);
        this.save(depositTransaction);
    }

    @Override
    public void saveDecrDeposit(Long userId, BigDecimal amount, String orderNum) {
        DepositTransaction depositTransaction = new DepositTransaction();
        depositTransaction.setUserId(userId);
        depositTransaction.setAmount(amount);
        depositTransaction.setDirection(2);
        depositTransaction.setTitle("扣除保证金");
        depositTransaction.setDescription(String.format("订单[%s]违约, 扣除保证金[%s]", orderNum, amount.setScale(2, RoundingMode.HALF_UP)));
        this.save(depositTransaction);
    }
}
