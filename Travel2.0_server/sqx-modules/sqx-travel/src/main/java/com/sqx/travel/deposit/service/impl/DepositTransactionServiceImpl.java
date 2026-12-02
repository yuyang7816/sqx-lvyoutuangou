package com.sqx.travel.deposit.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.service.sys.IUserService;
import com.sqx.travel.deposit.db.service.IDepositTransactionService;
import com.sqx.travel.deposit.domain.bo.DepositTransactionInfoBo;
import com.sqx.travel.deposit.domain.bo.DepositTransactionPageBo;
import com.sqx.travel.deposit.domain.bo.DepositTransactionSaveBo;
import com.sqx.travel.deposit.domain.bo.DepositTransactionUpdateBo;
import com.sqx.travel.deposit.domain.entity.DepositTransaction;
import com.sqx.travel.deposit.domain.vo.DepositTransactionVo;
import com.sqx.travel.deposit.service.DepositTransactionService;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 保证金交易明细 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-19 10:37:52
 */
@Service
public class DepositTransactionServiceImpl implements DepositTransactionService {

    @Resource
    private IDepositTransactionService iDepositTransactionService;
    @Resource
    private IUserService iUserService;

    @Override
    public void saveInfo(DepositTransactionSaveBo depositTransactionSaveBo) {
        DepositTransaction depositTransaction = new DepositTransaction();
        BeanUtils.copyProperties(depositTransactionSaveBo, depositTransaction);

        iDepositTransactionService.save(depositTransaction);
    }

    @Override
    public IPage<DepositTransactionVo> pageInfo(DepositTransactionPageBo depositTransactionPageBo) {
        Page<DepositTransaction> initPage = PageUtil.initPage(depositTransactionPageBo.getPage(), depositTransactionPageBo.getLimit());

        QueryWrapper<DepositTransaction> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByDesc(DepositTransaction::getCreateTime);

        IPage<DepositTransaction> iPage = iDepositTransactionService.page(initPage, queryWrapper);
        List<DepositTransactionVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (DepositTransaction record : iPage.getRecords()) {
                DepositTransactionVo vo = new DepositTransactionVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<DepositTransactionVo> voIPage = iDepositTransactionService.pageInfo(initPage, depositTransactionPageBo);
        return voIPage;
    }

    @Override
    public DepositTransactionVo info(DepositTransactionInfoBo depositTransactionInfoBo) {
        DepositTransaction depositTransaction = iDepositTransactionService.getById(depositTransactionInfoBo.getId());
        if (Objects.isNull(depositTransaction)) {
            throw new BizException("信息不存在");
        }

        DepositTransactionVo vo = new DepositTransactionVo();
        BeanUtils.copyProperties(depositTransaction, vo);
        return vo;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateInfo(DepositTransactionUpdateBo depositTransactionUpdateBo) {
        if (1 == depositTransactionUpdateBo.getDirection()) {
            iUserService.incrDeposit(depositTransactionUpdateBo.getUserId(), depositTransactionUpdateBo.getAmount());

            DepositTransaction depositTransaction = new DepositTransaction();
            depositTransaction.setUserId(depositTransactionUpdateBo.getUserId());
            depositTransaction.setAmount(depositTransactionUpdateBo.getAmount());
            depositTransaction.setDirection(depositTransactionUpdateBo.getDirection());
            depositTransaction.setTitle("管理员增加保证金");
            depositTransaction.setDescription("管理员增加保证金: " + depositTransactionUpdateBo.getAmount());
            iDepositTransactionService.save(depositTransaction);

            return;
        }

        if (2 == depositTransactionUpdateBo.getDirection()) {
            iUserService.decrDeposit(depositTransactionUpdateBo.getUserId(), depositTransactionUpdateBo.getAmount());

            DepositTransaction depositTransaction = new DepositTransaction();
            depositTransaction.setUserId(depositTransactionUpdateBo.getUserId());
            depositTransaction.setAmount(depositTransactionUpdateBo.getAmount());
            depositTransaction.setDirection(depositTransactionUpdateBo.getDirection());
            depositTransaction.setTitle("管理员扣除保证金");
            depositTransaction.setDescription("管理员扣除保证金: " + depositTransactionUpdateBo.getAmount());
            iDepositTransactionService.save(depositTransaction);

            return;
        }

        throw new BizException("不支持的操作");
    }

    @Override
    public void delete(DepositTransactionInfoBo depositTransactionInfoBo) {
        iDepositTransactionService.removeById(depositTransactionInfoBo.getId());
    }
}
