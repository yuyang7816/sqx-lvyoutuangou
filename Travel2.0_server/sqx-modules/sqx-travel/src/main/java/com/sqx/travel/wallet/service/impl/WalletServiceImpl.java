package com.sqx.travel.wallet.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.domain.travel.CashOutVo;
import com.sqx.domain.repository.domain.travel.PagePayBo;
import com.sqx.domain.repository.domain.travel.PayDetailsVo;
import com.sqx.domain.repository.entity.app.UserMoney;
import com.sqx.domain.repository.entity.app.UserMoneyDetails;
import com.sqx.domain.repository.entity.sys.CashOut;
import com.sqx.domain.repository.entity.sys.PayDetails;
import com.sqx.domain.repository.entity.travel.CashOutAccount;
import com.sqx.domain.repository.entity.travel.UserPointsDetail;
import com.sqx.domain.repository.mapper.sys.PayDetailsMapper;
import com.sqx.domain.repository.service.sys.ICashOutService;
import com.sqx.domain.repository.service.sys.IUserMoneyDetailsService;
import com.sqx.domain.repository.service.sys.IUserMoneyService;
import com.sqx.domain.repository.service.travel.ICashOutAccountService;
import com.sqx.domain.repository.service.travel.ISelfOrderService;
import com.sqx.domain.repository.service.travel.IUserPointsDetailService;
import com.sqx.travel.wallet.domain.bo.*;
import com.sqx.travel.wallet.domain.vo.UserPointsDetailVo;
import com.sqx.travel.wallet.enums.CashOutAccountStatus;
import com.sqx.travel.wallet.service.WalletService;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/7/23
 */
@Service
public class WalletServiceImpl implements WalletService {
    @Resource
    private IUserMoneyService userMoneyService;
    @Resource
    private IUserMoneyDetailsService userMoneyDetailsService;
    @Resource
    private ICashOutAccountService cashOutAccountService;
    @Resource
    private ICashOutService cashOutService;
    @Resource
    private IUserPointsDetailService iUserPointsDetailService;
    @Resource
    private PayDetailsMapper payDetailsMapper;
    @Resource
    private ISelfOrderService iSelfOrderService;

    @Override
    public Result info(Long userId) {
        UserMoney userMoney = userMoneyService.getOne(new QueryWrapper<UserMoney>()
                .lambda()
                .eq(UserMoney::getUserId, userId)
        );

        if (Objects.isNull(userMoney)) {
            throw new SqxException("获取钱包详情失败");
        }

        // 待结算金额
        BigDecimal waitSettleAmount = iSelfOrderService.sumWaitSettleAmount(userId);

        UserMoneyVo vo = new UserMoneyVo();
        vo.setUserId(userId);
        vo.setMoney(userMoney.getMoney());
        vo.setWaitSettleAmount(waitSettleAmount);

        return Result.success(vo);
    }

    @Override
    public Result detail(Integer page, Integer limit, UserMoneyDetailsBo userMoneyDetailsBo) {
        Page<UserMoneyDetails> initPage = PageUtil.initPage(page, limit);
        QueryWrapper<UserMoneyDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(userMoneyDetailsBo.getUserId()), UserMoneyDetails::getUserId, userMoneyDetailsBo.getUserId())
                .eq(Objects.nonNull(userMoneyDetailsBo.getClassify()), UserMoneyDetails::getClassify, userMoneyDetailsBo.getClassify())
                .eq(Objects.nonNull(userMoneyDetailsBo.getType()), UserMoneyDetails::getType, userMoneyDetailsBo.getType())
                .eq(Objects.nonNull(userMoneyDetailsBo.getState()), UserMoneyDetails::getState, userMoneyDetailsBo.getState())
                .orderByDesc(UserMoneyDetails::getCreateTime);

        IPage<UserMoneyDetails> detailsPage = userMoneyDetailsService.page(initPage, queryWrapper);

        return Result.success(detailsPage);
    }

    @Override
    public Result saveCashOutAccount(CashOutAccountSaveBo cashOutAccountSaveBo) {
        CashOutAccount cashOutAccount = new CashOutAccount();
        BeanUtils.copyProperties(cashOutAccountSaveBo, cashOutAccount);
        cashOutAccount.setStatus(CashOutAccountStatus.ENABLE.code());
        cashOutAccount.setUserId(cashOutAccountSaveBo.getUserId());

        return Result.success(cashOutAccountService.save(cashOutAccount));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result cashOut(CashOutBo cashOutBo) {
        // 查询用户余额
        UserMoney userMoney = getUserMoney(cashOutBo.getUserId());
        if (Objects.isNull(userMoney)) {
            throw new SqxException("用户钱包不存在");
        }

        if (0 < cashOutBo.getAmount().compareTo(userMoney.getMoney())) {
            throw new SqxException("钱包余额不足");
        }

        // 扣除用户余额
        UpdateWrapper<UserMoney> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserMoney::getUserId, cashOutBo.getUserId())
                .setSql("money = money - {0}", cashOutBo.getAmount());

        userMoneyService.update(new UserMoney(), updateWrapper);

        // 保存提现记录
        CashOut cashOut = buildCashOutSaveEntity(cashOutBo);
        cashOutService.save(cashOut);

        // 保存用户金额详情
        UserMoneyDetails userMoneyDetails = buildUserMoneyDetailsSaveEntity(cashOutBo);
        userMoneyDetailsService.save(userMoneyDetails);

        return Result.success();
    }

    /**
     * 管理平台确认提现
     * @param cashOutId
     * @return
     */
    @Override
    public Result confirmCashOut(Long cashOutId, Integer status, String reason) {
        CashOut cashOut = cashOutService.getById(cashOutId);
        if (Objects.isNull(cashOut)) {
            throw new SqxException("提现信息不存在");
        }

        if (1 == status) {
            cashOut.setState(1);
            cashOut.setRefund(reason);
            cashOutService.updateById(cashOut);
            return Result.success();
        }

        if (-1 == status) {
            cashOut.setState(-1);
            cashOut.setRefund(reason);
            cashOutService.updateById(cashOut);
            return Result.success();
        }

        userMoneyService.incr(cashOut.getUserId(), cashOut.getAmount());

        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(cashOut.getUserId());
        userMoneyDetails.setMoney(cashOut.getAmount());
        userMoneyDetails.setState(2);
        userMoneyDetails.setType(1);
        userMoneyDetails.setTitle("拒绝提现");
        userMoneyDetails.setContent("拒绝提现: " + cashOut.getAmount());
        userMoneyDetailsService.save(userMoneyDetails);

        return Result.failed();
    }

    @Override
    public Result collectMoney(CollectMoneyBo collectMoneyBo) {
        // 用户钱包
        QueryWrapper<UserMoney> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserMoney::getUserId, collectMoneyBo.getUserId());
        UserMoney userMoney = userMoneyService.getOne(queryWrapper);
        if (Objects.isNull(userMoney)) {
            throw new SqxException("用户钱包不存在");
        }

        // 添加余额
        UpdateWrapper<UserMoney> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserMoney::getUserId, collectMoneyBo.getUserId())
                .setSql("money = money + {0} and availableMoney = availableMoney + {1}", collectMoneyBo.getAmount(), collectMoneyBo.getAmount());

        userMoneyService.update(new UserMoney(), updateWrapper);
        return Result.success();
    }

    @Override
    public Result paymentQrCode(PaymentQrCodeBo paymentQrCodeBo) {
        // 用户钱包
        QueryWrapper<UserMoney> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserMoney::getUserId, paymentQrCodeBo.getUserId());
        UserMoney userMoney = userMoneyService.getOne(queryWrapper);
        if (Objects.isNull(userMoney)) {
            throw new SqxException("用户钱包不存在");
        }

        if (paymentQrCodeBo.getAmount().compareTo(userMoney.getMoney()) > 0) {
            throw new SqxException("余额不足");
        }

        // 扣除余额
        UpdateWrapper<UserMoney> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserMoney::getUserId, paymentQrCodeBo.getUserId())
                .setSql("money = money - {0} and availableMoney = availableMoney - {1}", paymentQrCodeBo.getAmount(), paymentQrCodeBo.getAmount());

        userMoneyService.update(new UserMoney(), updateWrapper);
        return Result.success();
    }

    @Override
    public Result cashOutRecord(Integer page, Integer limit, Long userId) {
        Page<CashOut> initPage = PageUtil.initPage(page, limit);

        QueryWrapper<CashOut> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(userId), CashOut::getUserId, userId)
                .orderByDesc(CashOut::getCreateTime);

        IPage<CashOut> cashOutPage = cashOutService.page(initPage, queryWrapper);

        return Result.success(cashOutPage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result topUp(TopUpBo topUpBo) {
        // 用户钱包
        QueryWrapper<UserMoney> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserMoney::getUserId, topUpBo.getUserId());
        UserMoney userMoney = userMoneyService.getOne(queryWrapper);
        if (Objects.isNull(userMoney)) {
            throw new SqxException("用户钱包不存在");
        }

        // 增加用户钱包余额
        UpdateWrapper<UserMoney> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserMoney::getUserId, topUpBo.getUserId())
                .setSql("money = money + {0}", topUpBo.getAmount());

        // 保存钱包详情
        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(topUpBo.getUserId());
        userMoneyDetails.setTitle("用户充值余额");
        userMoneyDetails.setClassify(3);
        userMoneyDetails.setType(1);
        userMoneyDetails.setState(1);
        userMoneyDetails.setMoney(topUpBo.getAmount());
        userMoneyDetails.setContent("用户充值余额");

        userMoneyDetailsService.save(userMoneyDetails);
        return Result.success();
    }

    @Override
    public List<CashOutAccount> account(Long userId) {
        List<CashOutAccount> cashOutAccountList = cashOutAccountService.list(new LambdaQueryWrapper<CashOutAccount>()
                .eq(CashOutAccount::getUserId, userId)
        );

        return cashOutAccountList;
    }

    @Override
    public void updateCashOutAccount(UpdateCashOutAccountBO updateCashOutAccountBO) {
        UpdateWrapper<CashOutAccount> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(CashOutAccount::getId, updateCashOutAccountBO.getCashOutId())
                .set(StringUtils.isNotBlank(updateCashOutAccountBO.getAccountName()), CashOutAccount::getAccountName, updateCashOutAccountBO.getAccountName())
                .set(StringUtils.isNotBlank(updateCashOutAccountBO.getAccountNumber()), CashOutAccount::getAccountNumber, updateCashOutAccountBO.getAccountNumber()
                );

        cashOutAccountService.update(new CashOutAccount(), updateWrapper);
    }

    @Override
    public void deleteCashOutAccount(DeleteCashOutAccountBO deleteCashOutAccountBO) {
        cashOutAccountService.removeById(deleteCashOutAccountBO.getCashOutId());
    }

    @Override
    public IPage<UserPointsDetailVo> userPointsPage(UserPointsDetailPageBo userPointsDetailPageBo) {
        Page<UserPointsDetail> initPage = PageUtil.initPage(userPointsDetailPageBo.getPage(), userPointsDetailPageBo.getLimit());

        QueryWrapper<UserPointsDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(userPointsDetailPageBo.getUserId()), UserPointsDetail::getUserId, userPointsDetailPageBo.getUserId())
                .eq(Objects.nonNull(userPointsDetailPageBo.getType()), UserPointsDetail::getType, userPointsDetailPageBo.getType())
                .orderByDesc(UserPointsDetail::getCreateTime);

        IPage<UserPointsDetail> iPage = iUserPointsDetailService.page(initPage, queryWrapper);
        List<UserPointsDetailVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (UserPointsDetail record : iPage.getRecords()) {
                UserPointsDetailVo vo = new UserPointsDetailVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<UserPointsDetailVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public Result cashOutList(Integer page, Integer limit, String userName, String phone, Integer state, Long userId, String startTime, String endTime, Integer classify) {
        Page<CashOut> initPage = PageUtil.initPage(page, limit);
        IPage<CashOutVo> cashOutIPage =  cashOutService.cashOutList(initPage, userName, phone, state, userId, startTime, endTime, classify);

        return Result.success(cashOutIPage);
    }

    @Override
    public Result pagePay(Integer page, Integer limit, PagePayBo pagePayBo) {
        Page<PayDetails> initPage = PageUtil.initPage(page, limit);

        IPage<PayDetailsVo> voIPage = payDetailsMapper.pagePay(initPage, pagePayBo);

        return Result.success(voIPage);
    }

    @Override
    public void updateUserMoney(UpdateUserMoneyBo updateUserMoneyBo) {
        if (Objects.equals("incr", updateUserMoneyBo.getOpt())) {
            userMoneyService.incr(updateUserMoneyBo.getUserId(), updateUserMoneyBo.getMoney());

            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(updateUserMoneyBo.getUserId());
            userMoneyDetails.setMoney(updateUserMoneyBo.getMoney());
            userMoneyDetails.setTitle("系统增加金额");
            userMoneyDetails.setContent(String.format("系统增加金额: %s", updateUserMoneyBo.getMoney()));
            userMoneyDetails.setType(1);
            userMoneyDetails.setState(2);
            userMoneyDetailsService.save(userMoneyDetails);
        }

        if (Objects.equals("decr", updateUserMoneyBo.getOpt())) {
            userMoneyService.decr(updateUserMoneyBo.getUserId(), updateUserMoneyBo.getMoney());

            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(updateUserMoneyBo.getUserId());
            userMoneyDetails.setMoney(updateUserMoneyBo.getMoney());
            userMoneyDetails.setTitle("系统减少金额");
            userMoneyDetails.setContent(String.format("系统减少金额: %s", updateUserMoneyBo.getMoney()));
            userMoneyDetails.setType(2);
            userMoneyDetails.setState(2);
            userMoneyDetailsService.save(userMoneyDetails);
        }
    }

    private void updateCashOut(Long cashOutId, String orderNo) {
        UpdateWrapper<CashOut> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(CashOut::getId, cashOutId)
                .set(CashOut::getState, 1)
                .set(CashOut::getOutTime, LocalDateTime.now())
                .set(CashOut::getOrderNo, orderNo);

        // 更新转账订单
        cashOutService.update(new CashOut(), updateWrapper);
    }

    private UserMoneyDetails buildUserMoneyDetailsSaveEntity(CashOutBo cashOutBo) {
        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(cashOutBo.getUserId());
        userMoneyDetails.setTitle("用户提现");
        userMoneyDetails.setClassify(3);
        userMoneyDetails.setType(2);
        userMoneyDetails.setState(1);
        userMoneyDetails.setMoney(cashOutBo.getAmount());
        userMoneyDetails.setContent("用户发起提现，金额: " + cashOutBo.getAmount().toEngineeringString());

        return userMoneyDetails;
    }

    private CashOut buildCashOutSaveEntity(CashOutBo cashOutBo) {
        CashOut cashOut = new CashOut();
        cashOut.setUserId(cashOutBo.getUserId());
        cashOut.setAmount(cashOutBo.getAmount());
        cashOut.setOutFlag(false);
        cashOut.setState(0);
        cashOut.setClassify(cashOutBo.getType());

        return cashOut;
    }

    /**
     * 查询用户余额
     * @param userId
     * @return
     */
    private UserMoney getUserMoney(Long userId) {
        QueryWrapper<UserMoney> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(UserMoney::getUserId, userId);

        return userMoneyService.getOne(queryWrapper);
    }
}
