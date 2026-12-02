package com.sqx.travel.referral.withdraw.db.service.impl;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.travel.referral.withdraw.db.mapper.WithdrawRecordMapper;
import com.sqx.travel.referral.withdraw.db.service.IWithdrawRecordService;
import com.sqx.travel.referral.withdraw.domain.bo.WithdrawRecordPageBo;
import com.sqx.travel.referral.withdraw.domain.entity.WithdrawRecord;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 提现记录 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-05 10:10:32
 */
@Service
public class IWithdrawRecordServiceImpl extends ServiceImpl<WithdrawRecordMapper, WithdrawRecord> implements IWithdrawRecordService {

    @Override
    public IPage<WithdrawRecord> pageInfo(Page<WithdrawRecord> initPage, WithdrawRecordPageBo withdrawRecordPageBo) {
        return this.baseMapper.pageInfo(initPage, withdrawRecordPageBo);
    }
}
