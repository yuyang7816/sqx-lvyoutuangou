package com.sqx.domain.repository.service.sys.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.entity.app.UserMoney;
import com.sqx.domain.repository.mapper.app.UserMoneyDao;
import com.sqx.domain.repository.service.sys.IUserMoneyDetailsService;
import com.sqx.domain.repository.service.sys.IUserMoneyService;
import com.sqx.domain.repository.service.sys.IUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;


@Service
@Slf4j
public class UserMoneyServiceImpl extends ServiceImpl<UserMoneyDao, UserMoney> implements IUserMoneyService {

    @Autowired
    private IUserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private IUserService userService;

    @Override
    public UserMoney getUserMoneyByUserId(Long userId) {
        UserMoney userMoney = this.getOne(new QueryWrapper<UserMoney>().eq("user_id", userId));
        if (userMoney == null) {
            userMoney = new UserMoney();
            userMoney.setUserId(userId);
            userMoney.setMoney(BigDecimal.ZERO);
            this.updateById(userMoney);
        }
        return userMoney;
    }

    @Override
    public void updateMoney(int type, Long userId, BigDecimal money) {
        baseMapper.updateMayMoney(type, userId, money);
    }

    @Override
    public void rateParentUserMoney(BigDecimal money, Long userId, String ordersNo) {
//        UserEntity userEntity = userService.getById(userId);
//        BigDecimal oneRate = BigDecimal.ZERO;
//        BigDecimal twoRate = BigDecimal.ZERO;
//        UserEntity zhiUser = userService.queryByInvitationCode(userEntity.getInviterCode());
//        if (zhiUser != null) {
//            if (zhiUser.getZhiRate().doubleValue() != 0 && zhiUser.getZhiRate().doubleValue() > 0) {
//                BigDecimal peiMoney = money.multiply(zhiUser.getZhiRate()).setScale(2,BigDecimal.ROUND_DOWN);
//                updateMoney(1, zhiUser.getUserId(), peiMoney);
//                UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
//                userMoneyDetails.setUserId(zhiUser.getUserId());
//                userMoneyDetails.setByUserId(userId);
//                userMoneyDetails.setTitle("一级佣金，自营订单完成：" + ordersNo);
//                userMoneyDetails.setContent("一级佣金订单完成，到账金额：" + peiMoney);
//                userMoneyDetails.setType(1);
//                userMoneyDetails.setClassify(1);
//                userMoneyDetails.setMoney(peiMoney);
//                userMoneyDetails.setCreateTime(DateUtils.format(new Date()));
//                userMoneyDetailsService.save(userMoneyDetails);
//
//                //非直属
//                UserEntity feiUser = userService.queryByInvitationCode(zhiUser.getInviterCode());
//                if (feiUser != null) {
//                    if (feiUser.getFeiRate().doubleValue() != 0 && feiUser.getFeiRate().doubleValue() > 0) {
//                        peiMoney = money.multiply(feiUser.getFeiRate()).setScale(2,BigDecimal.ROUND_DOWN);
//                        userMoneyService.updateMoney(1, feiUser.getUserId(), peiMoney);
//                        userMoneyDetails = new UserMoneyDetails();
//                        userMoneyDetails.setUserId(feiUser.getUserId());
//                        userMoneyDetails.setByUserId(userId);
//                        userMoneyDetails.setTitle("二级佣金,自营订单完成：" + ordersNo);
//                        userMoneyDetails.setContent("二级佣金订单完成，到账金额：" + peiMoney);
//                        userMoneyDetails.setType(1);
//                        userMoneyDetails.setClassify(2);
//                        userMoneyDetails.setMoney(peiMoney);
//                        userMoneyDetails.setCreateTime(DateUtils.format(new Date()));
//                        userMoneyDetailsService.save(userMoneyDetails);
//                    }
//                }
//            }
//        }
    }

    @Override
    public void incr(Long userId, BigDecimal money) {
        this.baseMapper.incr(userId, money);
    }

    @Override
    public void decr(Long userId, BigDecimal money) {
        this.baseMapper.decr(userId, money);
    }
}
