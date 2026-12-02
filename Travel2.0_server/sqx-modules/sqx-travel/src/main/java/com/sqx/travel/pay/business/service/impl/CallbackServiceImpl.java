package com.sqx.travel.pay.business.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.sqx.common.core.exception.BizException;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.app.UserMoneyDetails;
import com.sqx.domain.repository.entity.sys.PayDetails;
import com.sqx.domain.repository.entity.travel.SelfOrder;
import com.sqx.domain.repository.entity.travel.TravelBaseInfo;
import com.sqx.domain.repository.mapper.app.UserMoneyDao;
import com.sqx.domain.repository.mapper.app.UserMoneyDetailsDao;
import com.sqx.domain.repository.mapper.sys.PayDetailsMapper;
import com.sqx.domain.repository.service.sys.IUserService;
import com.sqx.domain.repository.service.travel.ISelfOrderService;
import com.sqx.domain.repository.service.travel.ITravelBaseInfoService;
import com.sqx.travel.deposit.db.service.IDepositTransactionService;
import com.sqx.travel.notification.service.INotifyService;
import com.sqx.travel.order.enums.OrderStatus;
import com.sqx.travel.pay.business.service.CallbackService;
import com.sqx.travel.pay.enums.BusinessType;
import com.sqx.travel.pay.enums.PlatformEnum;
import com.sqx.travel.publication.record.db.service.IPublicationRecordService;
import com.sqx.travel.vip.plan.db.service.IVipPlanService;
import com.sqx.travel.vip.plan.domain.entity.VipPlan;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/4/21
 *
 * 回调业务
 */
@Slf4j
@Service
public class CallbackServiceImpl implements CallbackService {

    @Resource
    private PayDetailsMapper payDetailsMapper;
    @Resource
    private IVipPlanService iVipPlanService;
    @Resource
    private IUserService iUserService;
    @Resource
    private IPublicationRecordService iPublicationRecordService;
    @Resource
    private UserMoneyDao userMoneyDao;
    @Resource
    private UserMoneyDetailsDao userMoneyDetailsDao;
    @Resource
    private ISelfOrderService iSelfOrderService;
    @Resource
    private ITravelBaseInfoService iTravelBaseInfoService;
    @Resource
    private IDepositTransactionService iDepositTransactionService;
    @Resource
    private INotifyService iNotifyService;

    @Override
    public void successProcess(String orderNo, String tradeNo) {
        log.info("回调业务处理");

        PayDetails payDetails = getPayDetails(orderNo);
        if (0 != payDetails.getState()) {
            return;
        }

        if (Objects.equals(payDetails.getBusinessType(), BusinessType.RECHARGE.getCode())) {
            handlerRecharge(payDetails, tradeNo);
        } else if (Objects.equals(payDetails.getBusinessType(), BusinessType.VIP.getCode())) {
            handlerVip(payDetails, tradeNo);
        } else if (Objects.equals(payDetails.getBusinessType(), BusinessType.ORDER.getCode())) {
            handlerOrder(payDetails, tradeNo);
        } else if (Objects.equals(payDetails.getBusinessType(), BusinessType.PUBLISH_NUM.getCode())) {
            handlerPublishNum(payDetails, tradeNo);
        }  else if (Objects.equals(payDetails.getBusinessType(), BusinessType.DEPOSIT.getCode())) {
            handlerDeposit(payDetails, tradeNo);
        } else {
            throw new BizException("不支持的业务类型");
        }
    }

    private void handlerDeposit(PayDetails payDetails, String tradeNo) {
        UserEntity userEntity = iUserService.getById(payDetails.getUserId());
        if (Objects.isNull(userEntity)) {
            throw new BizException("用户信息不存在");
        }

        iUserService.incrDeposit(payDetails.getUserId(), payDetails.getAmount());

        payDetails.setState(1);
        payDetails.setPayTime(LocalDateTime.now());
        payDetails.setTradeNo(tradeNo);
        payDetailsMapper.updateById(payDetails);

        // 缴纳保证金明细
        iDepositTransactionService.saveDeposit(payDetails.getUserId(), payDetails.getAmount());

        if (payDetails.getPlatform().equals(PlatformEnum.LOCAL.getCode())) {
            userMoneyDao.decr(payDetails.getUserId(), payDetails.getAmount());

            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(userEntity.getUserId());
            userMoneyDetails.setMoney(payDetails.getAmount());
            userMoneyDetails.setTitle("缴纳保证金");
            userMoneyDetails.setContent(String.format("缴纳保证金: [%s]", payDetails.getAmount()));
            userMoneyDetails.setClassify(4);
            userMoneyDetails.setState(2);
            userMoneyDetails.setType(2);
            userMoneyDetailsDao.insert(userMoneyDetails);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public void handlerPublishNum(PayDetails payDetails, String tradeNo) {
        String extend = payDetails.getExtend();
        JSONObject extendJson = JSONObject.parseObject(extend);
        Integer num = extendJson.getInteger("num");

        UserEntity userEntity = iUserService.getById(payDetails.getUserId());
        if (Objects.isNull(userEntity)) {
            throw new BizException("用户不存在");
        }

        // 用户发布次数
        iUserService.incrPublicNum(userEntity.getUserId(), num);

        // 发布次数记录
        iPublicationRecordService.savePurchase(userEntity.getUserId(), num);

        payDetails.setState(1);
        payDetails.setPayTime(LocalDateTime.now());
        payDetails.setTradeNo(tradeNo);
        payDetailsMapper.updateById(payDetails);

        if (payDetails.getPlatform().equals(PlatformEnum.LOCAL.getCode())) {
            userMoneyDao.decr(payDetails.getUserId(), payDetails.getAmount());

            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(userEntity.getUserId());
            userMoneyDetails.setMoney(payDetails.getAmount());
            userMoneyDetails.setTitle("购买发布次数");
            userMoneyDetails.setContent(String.format("购买发布次数: [%d]次", num));
            userMoneyDetails.setClassify(2);
            userMoneyDetails.setState(2);
            userMoneyDetails.setType(2);
            userMoneyDetailsDao.insert(userMoneyDetails);
        }
    }

    /**
     * vip回调业务
     * @param payDetails 支付详情
     * @param tradeNo 第三方流水号
     */
    private void handlerVip(PayDetails payDetails, String tradeNo) {
        String extend = payDetails.getExtend();
        JSONObject extendJson = JSONObject.parseObject(extend);
        Long vipPlanId = extendJson.getLong("vipPlanId");

        VipPlan vipPlan = iVipPlanService.getById(vipPlanId);
        if (Objects.isNull(vipPlan)) {
            throw new BizException("会员信息不存在");
        }

        UserEntity userEntity = iUserService.getById(payDetails.getUserId());
        if (Objects.isNull(userEntity)) {
            throw new BizException("用户不存在");
        }

        if (Objects.equals(userEntity.getIsVip(), 0)) {
            // 新开会员
            userEntity.setIsVip(1);
            userEntity.setVipEndTime(LocalDateTime.now().plusMonths(vipPlan.getMonth()));
        } else if (Objects.equals(userEntity.getIsVip(), 1)) {
            // 续费
            LocalDateTime vipEndTime = userEntity.getVipEndTime().plusMonths(vipPlan.getMonth());
            userEntity.setVipEndTime(vipEndTime);
        }

        iUserService.updateById(userEntity);

        payDetails.setState(1);
        payDetails.setPayTime(LocalDateTime.now());
        payDetails.setTradeNo(tradeNo);
        payDetailsMapper.updateById(payDetails);
    }

    /**
     * 订单回调业务
     * @param payDetails 支付详情
     * @param tradeNo 第三方流水号
     */
    @Transactional(rollbackFor = Exception.class)
    public void handlerOrder(PayDetails payDetails, String tradeNo) {
        // 更新支付详情
        UpdateWrapper<PayDetails> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(PayDetails::getOrderNo, payDetails.getOrderNo())
                .set(PayDetails::getTradeNo, tradeNo)
                .set(PayDetails::getState, 1)
                .set(PayDetails::getPayTime, LocalDateTime.now());

        payDetailsMapper.update(new PayDetails(), updateWrapper);

        SelfOrder selfOrder = iSelfOrderService.getOne(new LambdaQueryWrapper<SelfOrder>()
                .eq(SelfOrder::getOrderNum, payDetails.getOrderNo())
        );
        if (Objects.isNull(selfOrder)) {
            throw new BizException("订单不存在");
        }

        TravelBaseInfo travelBaseInfo = iTravelBaseInfoService.getById(selfOrder.getGoodsId());
        if (Objects.isNull(travelBaseInfo)) {
            throw new BizException("旅游信息不存在");
        }

        // 更新订单状态
        selfOrder.setStatus(OrderStatus.PAYED.code());
        iSelfOrderService.updateById(selfOrder);

        if (Objects.equals(payDetails.getPlatform(), PlatformEnum.LOCAL.getCode())) {
            // 扣除用户零钱
            userMoneyDao.decr(selfOrder.getUserId(), selfOrder.getPayMoney());
            // 保存零钱减少明细
            UserMoneyDetails orderUserMoneyDetails = new UserMoneyDetails();
            orderUserMoneyDetails.setUserId(selfOrder.getUserId());
            orderUserMoneyDetails.setMoney(payDetails.getAmount());
            orderUserMoneyDetails.setTitle("购买团游");
            orderUserMoneyDetails.setContent(String.format("购买团游花费【%s】元", payDetails.getAmount()));
            orderUserMoneyDetails.setClassify(2);
            orderUserMoneyDetails.setType(2);
            orderUserMoneyDetails.setState(2);

            userMoneyDetailsDao.insert(orderUserMoneyDetails);
        }

        // 用户下单成功，通知商户
        iNotifyService.userSaveOrder(travelBaseInfo.getPublisherId(), travelBaseInfo.getTitle());
    }

    /**
     * 充值余额回调业务
     * @param payDetails 支付详情
     */
    @Transactional(rollbackFor = Exception.class)
    public void handlerRecharge(PayDetails payDetails, String tradeNo) {
        // 更新支付详情
        UpdateWrapper<PayDetails> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(PayDetails::getOrderNo, payDetails.getOrderNo())
                .set(PayDetails::getTradeNo, tradeNo)
                .set(PayDetails::getState, 1)
                .set(PayDetails::getPayTime, LocalDateTime.now());

        payDetailsMapper.update(new PayDetails(), updateWrapper);

        // 新增用户余额
        userMoneyDao.incr(payDetails.getUserId(), payDetails.getAmount());

        // 保存用户钱包详情
        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(payDetails.getUserId());
        userMoneyDetails.setMoney(payDetails.getAmount());
        userMoneyDetails.setTitle("充值余额");
        userMoneyDetails.setContent(String.format("充值余额【%s】元", payDetails.getAmount()));
        userMoneyDetails.setClassify(2);
        userMoneyDetails.setType(1);
        userMoneyDetails.setState(2);

        userMoneyDetailsDao.insert(userMoneyDetails);
    }

    private PayDetails getPayDetails(String orderNo) {
        QueryWrapper<PayDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PayDetails::getOrderNo, orderNo);
        PayDetails payDetails = payDetailsMapper.selectOne(queryWrapper);
        if (Objects.isNull(payDetails)) {
            throw new BizException("支付详情不存在");
        }

        return payDetails;
    }
}
