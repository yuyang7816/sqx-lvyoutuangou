package com.sqx.travel.referral.user.db.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.core.exception.BizException;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.service.sys.IUserService;
import com.sqx.travel.referral.commission.db.service.IReferralCommissionService;
import com.sqx.travel.referral.commission.domain.entity.ReferralCommission;
import com.sqx.travel.referral.user.db.mapper.ReferralUserCommissionMapper;
import com.sqx.travel.referral.user.db.service.IReferralUserCommissionService;
import com.sqx.travel.referral.user.domain.entity.ReferralUserCommission;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * <p>
 * 用户佣金 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-04 14:44:53
 */
@Slf4j
@Service
public class IReferralUserCommissionServiceImpl extends ServiceImpl<ReferralUserCommissionMapper, ReferralUserCommission> implements IReferralUserCommissionService {

    @Resource
    private ReferralUserCommissionMapper referralUserCommissionMapper;
    @Resource
    private IUserService iUserService;
    @Resource
    private IReferralCommissionService iReferralCommissionService;

    @Override
    public void incr(Long userId, BigDecimal commission) {
        referralUserCommissionMapper.incr(userId, commission);
    }

    @Override
    public ReferralUserCommission getByUserId(Long userId) {
        QueryWrapper<ReferralUserCommission> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ReferralUserCommission::getUserId, userId);

        return this.getOne(queryWrapper);
    }

    @Override
    public void decr(Long userId, BigDecimal amount) {
        referralUserCommissionMapper.decr(userId, amount);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void computeOrderCommission(Long userId, Long orderId, BigDecimal amount) {
        UserEntity userEntity = iUserService.getById(userId);
        if (Objects.isNull(userEntity)) {
            log.error("用户信息不存在: [{}]", userId);
            throw new BizException("用户信息不存在");
        }

        // 上级用户
        UserEntity supUser = iUserService.getByInvitationCode(userEntity.getSuperiorInvitationCode());
        if (Objects.isNull(supUser)) {
            log.info("用户[{}]没有上级用户，无需计算佣金", userId);
            return;
        }

        // 佣金比例
        BigDecimal commissionRate = supUser.getCommissionRate();

        // 上级佣金金额
        BigDecimal commission = amount.multiply(commissionRate);

        // 增加用户佣金
        this.incr(supUser.getUserId(), commission);

        // 记录佣金记录
        ReferralCommission referralCommission = new ReferralCommission();
        referralCommission.setUserId(supUser.getUserId());
        referralCommission.setOrderId(orderId);
        referralCommission.setRate(commissionRate);
        referralCommission.setAmount(commission);
        referralCommission.setType(1);
        iReferralCommissionService.save(referralCommission);
    }
}
