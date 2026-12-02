package com.sqx.domain.repository.service.sys.impl;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.CashOutVo;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.app.UserMoneyDetails;
import com.sqx.domain.repository.entity.sys.CashOut;
import com.sqx.domain.repository.mapper.sys.CashOutMapper;
import com.sqx.domain.repository.service.sys.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * 提现申请记录
 */
@Service
public class CashOutServiceImpl extends ServiceImpl<CashOutMapper, CashOut> implements ICashOutService {
    @Resource
    private CommonInfoService commonInfoService;
    @Resource
    private IUserService userService;
    @Resource
    private IUserMoneyService userMoneyService;
    @Resource
    private IUserMoneyDetailsService userMoneyDetailsService;

    @Override
    @Transactional
    public Result cashMoney(Long userId, BigDecimal money, Integer classify, Integer type) {
        if (classify == null) {
            classify = 1;
        }
        if (Objects.isNull(money) || money.compareTo(BigDecimal.ZERO) <= 0) {
            return Result.failed("请不要输入小于0的数字,请输入正确的提现金额！");
        }
        //最低提现金额
        String cashoutMinQuota = commonInfoService.getCommonValue(112);
        if (money.compareTo(new BigDecimal(cashoutMinQuota)) < 0) {
            return Result.failed("输入金额不满足最低提现金额，请重新输入！");
        }
        //最高提现金额
        String cashoutMaxQuota = commonInfoService.getCommonValue(153);
        if (money.compareTo(new BigDecimal(cashoutMaxQuota)) > 0) {
            return Result.failed(-100, "输入金额过大，不能大于" + cashoutMaxQuota + "，请重新输入！");
        }
        UserEntity userEntity = userService.getById(userId);
        if (classify == 2 || classify == 3) {
            // 微信提现方式 1自动 2手动
            String value = commonInfoService.getCommonValue(244);
            if ("2".equals(value)) {
                if (StringUtils.isEmpty(userEntity.getWxImg())) {
                    return Result.failed("请绑定微信提现收款码！");
                }
            }
        }
        String one3 = commonInfoService.getCommonValue(154);
        //手续费
        BigDecimal chargeRate = new BigDecimal(commonInfoService.getCommonValue(152));
        // 计算提现金额所需要的手续费  小于0.01 的按0.01来算
        BigDecimal charge = chargeRate.multiply(money);
        if (charge.compareTo(BigDecimal.ZERO) < 0) {
            charge = BigDecimal.valueOf(0.00);
        }

        //查询账户的余额
        BigDecimal userMoney;
        userMoney = userMoneyService.getUserMoneyByUserId(userId).getMoney();
        if (money.compareTo(userMoney) > 0) {
            return Result.failed("金额不足，请输入正确的金额！");
        }
        //提现判断金额是否足够
        //金额 = 提现金额+手续费
        BigDecimal moneySum = money.add(charge);
        //金额 = 提现金额+手续费
        BigDecimal moneySub = money.subtract(charge);
        if ((userMoney).compareTo(moneySum) >= 0) { //用户金额足够
            //扣除可提现金额直接在数据库进行操作
            //增加金额操作记录
            BigDecimal moneys = money.divide(new BigDecimal(one3), RoundingMode.CEILING);
            userMoneyService.updateMoney(2, userId, moneySum);
            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setTitle("提现：" + moneys);

            userMoneyDetails.setType(2);
            userMoneyDetails.setMoney(moneySum);

            CashOut cashOut = new CashOut();
            cashOut.setState(0);
            cashOut.setClassify(classify);
            if (classify == 2 || classify == 3) {
                cashOut.setWxImg(userEntity.getWxImg());
                userMoneyDetails.setContent("微信提现：" + moneys + "，扣除金额：" + moneySum + "，手续费：" + charge);
            } else {
                userMoneyDetails.setContent("支付宝提现：" + moneys + "，扣除金额：" + moneySum + "，手续费：" + charge);
            }
            //cashOut.setZhifubao(userEntity.getZhiFuBao());
            //cashOut.setZhifubaoName(userEntity.getZhiFuBaoName());
            cashOut.setAmount(moneys);
            cashOut.setCreateTime(LocalDateTime.now());
            cashOut.setUserId(userEntity.getUserId());
            //cashOut.setRate(moneySum);
            cashOut.setOrderNo(String.valueOf(System.currentTimeMillis()));
            baseMapper.insert(cashOut);
            userMoneyDetailsService.save(userMoneyDetails);
            //扣除金额直接在数据库进行操作
            return Result.success("提现成功，将在三个工作日内到账，请耐心等待！");
        } else {
            //扣除可提现金额直接在数据库进行操作
            //增加金额操作记录
            BigDecimal moneys = money.divide(new BigDecimal(one3), RoundingMode.CEILING);
            userMoneyService.updateMoney(2, userId, moneys);
            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setTitle("提现：" + moneys);
            userMoneyDetails.setContent("支付宝提现：" + moneys + "，扣除金额：" + money + "，手续费：" + charge);
            userMoneyDetails.setType(2);
            //userMoneyDetails.setFlag(2);
            userMoneyDetails.setMoney(money);
            userMoneyDetailsService.save(userMoneyDetails);
            CashOut cashOut = new CashOut();
            cashOut.setState(0);
            cashOut.setClassify(classify);
            if (classify == 2 || classify == 3) {
                cashOut.setWxImg(userEntity.getWxImg());
                userMoneyDetails.setContent("微信提现：" + moneys + "，扣除金额：" + moneySum + "，手续费：" + charge);
            } else {
                userMoneyDetails.setContent("支付宝提现：" + moneys + "，扣除金额：" + moneySum + "，手续费：" + charge);
            }
            //cashOut.setZhifubao(userEntity.getZhiFuBao());
            //cashOut.setZhifubaoName(userEntity.getZhiFuBaoName());
            cashOut.setAmount(moneys);
            cashOut.setCreateTime(LocalDateTime.now());
            cashOut.setUserId(userEntity.getUserId());
            //cashOut.setRate(money);
            cashOut.setOrderNo(String.valueOf(System.currentTimeMillis()));
            baseMapper.insert(cashOut);
            return Result.success("提现成功，将在三个工作日内到账，请耐心等待！");
        }
    }

    @Override
    public IPage<CashOutVo> cashOutList(Page<CashOut> initPage, String userName, String phone, Integer state, Long userId, String startTime, String endTime, Integer classify) {
        return baseMapper.cashOutList(initPage, userName, phone, state, userId, startTime, endTime, classify);
    }
}
