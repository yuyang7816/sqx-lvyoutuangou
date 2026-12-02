package com.sqx.travel.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.domain.travel.OrderAdminPageBo;
import com.sqx.domain.repository.domain.travel.OrderAdminPageVo;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.app.UserMoney;
import com.sqx.domain.repository.entity.app.UserMoneyDetails;
import com.sqx.domain.repository.entity.sys.PayDetails;
import com.sqx.domain.repository.entity.travel.*;
import com.sqx.domain.repository.mapper.app.UserDao;
import com.sqx.domain.repository.service.sys.IUserMoneyDetailsService;
import com.sqx.domain.repository.service.sys.IUserMoneyService;
import com.sqx.domain.repository.service.sys.IUserService;
import com.sqx.domain.repository.service.sys.PayDetailsService;
import com.sqx.domain.repository.service.travel.*;
import com.sqx.travel.deposit.db.service.IDepositTransactionService;
import com.sqx.travel.notification.service.INotifyService;
import com.sqx.travel.order.domain.bo.*;
import com.sqx.travel.order.domain.vo.SelfOrderInfoVo;
import com.sqx.travel.order.enums.OrderStatus;
import com.sqx.travel.order.enums.UserMoneyType;
import com.sqx.travel.order.enums.VerifyStatus;
import com.sqx.travel.order.service.SelfOrderService;
import com.sqx.travel.pay.enums.PlatformEnum;
import com.sqx.travel.pay.service.AlipayService;
import com.sqx.travel.pay.service.LocalpayService;
import com.sqx.travel.pay.service.WxPayService;
import com.sqx.travel.policy.db.service.IBreachPolicyService;
import com.sqx.travel.referral.user.db.service.IReferralUserCommissionService;
import com.sqx.travel.tour.enums.TravelBaseInfoStatus;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Slf4j
@Service
public class SelfOrderServiceImpl implements SelfOrderService {
    @Resource
    private ISelfOrderService selfOrderService;
    @Resource
    private ITravelBaseInfoService travelBaseInfoService;
    @Resource
    private ITravelApplyInfoService travelApplyInfoService;
    @Resource
    private IUserService userService;
    @Resource
    private IUserMoneyService userMoneyService;
    @Resource
    private IUserMoneyDetailsService userMoneyDetailsService;
    @Resource
    private ITbCouponUserService couponUserService;
    @Resource
    private ITravelTimePeriodService travelTimePeriodService;
    @Resource
    private UserDao userDao;
    @Resource
    private IUserPointsDetailService iUserPointsDetailService;
    @Resource
    private IReferralUserCommissionService iReferralUserCommissionService;
    @Resource
    private IBreachPolicyService iBreachPolicyService;
    @Resource
    private PayDetailsService payDetailsService;
    @Resource
    private LocalpayService localpayService;
    @Resource
    private WxPayService wxPayService;
    @Resource
    private AlipayService alipayService;
    @Resource
    private IDepositTransactionService depositTransactionService;
    @Resource
    private INotifyService iNotifyService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result save(SelfOrderSaveBo selfOrderSaveBo) {
        // 校验报名信息
        checkApplyInfo(selfOrderSaveBo.getTravelApplyInfoList());

        TravelBaseInfo travelBaseInfo = travelBaseInfoService.getById(selfOrderSaveBo.getGoodsId());
        if (Objects.isNull(travelBaseInfo)) {
            throw new SqxException("旅游信息不存在");
        }

        long applyCount = travelApplyInfoService.count(new LambdaQueryWrapper<TravelApplyInfo>()
                .eq(TravelApplyInfo::getTimePeriodId, selfOrderSaveBo.getTimePeriodId())
        );
        if (selfOrderSaveBo.getTravelApplyInfoList().size() > (travelBaseInfo.getNumber() - applyCount)) {
            throw new BizException(String.format("抱歉, 超过最大成团人数, 还有%s个名额", travelBaseInfo.getNumber() - applyCount));
        }

        SelfOrder order = new SelfOrder();
        BeanUtils.copyProperties(selfOrderSaveBo, order);
        order.setOrderNum(getGeneralOrder());
        order.setStatus(OrderStatus.WAIT.code());
        order.setVerifyStatus(VerifyStatus.UNSETTLED.getCode());

        // 处理优惠券
        if (selfOrderSaveBo.getUserCouponsId() != null) {
            QueryWrapper<TbCouponUser> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda()
                    .eq(TbCouponUser::getCouponId, selfOrderSaveBo.getUserCouponsId())
                    .eq(TbCouponUser::getUserId, selfOrderSaveBo.getUserId())
                    .eq(TbCouponUser::getStatus, 0);

            TbCouponUser tbCouponUser = couponUserService.getOne(queryWrapper);
            if (Objects.isNull(tbCouponUser)) {
                throw new SqxException("未持有当前优惠券");
            }
            if (tbCouponUser.getStatus() == 1) {
                throw new SqxException("当前优惠券已使用");
            }
            if (tbCouponUser.getStatus() == 2) {
                throw new SqxException("当前优惠券已失效");
            }
            //如果订单金额大于优惠券最小订单金额
            if (selfOrderSaveBo.getPrice().compareTo(tbCouponUser.getMinMoney()) < 0) {
                throw new SqxException("订单金额不满足最低满减金额");
            }
            tbCouponUser.setStatus(1);
            couponUserService.updateById(tbCouponUser);

//            order.setPayMoney(selfOrderSaveBo.getPrice().subtract(tbCouponUser.getMoney()));
            order.setCouponMoney(tbCouponUser.getMoney());
        }

        // 处理积分抵扣
        if (Objects.nonNull(selfOrderSaveBo.getPoints()) && selfOrderSaveBo.getPoints() > 0) {
            // 扣除用户积分
            userDao.decrPoints(selfOrderSaveBo.getUserId(), selfOrderSaveBo.getPoints());

            // 保存积分记录
            iUserPointsDetailService.saveOrderPoints(selfOrderSaveBo.getUserId(), selfOrderSaveBo.getPoints(), travelBaseInfo.getTitle());
        }

        selfOrderService.save(order);

        // 保存报名人信息
        List<TravelApplyInfo> travelApplyInfoList = selfOrderSaveBo.getTravelApplyInfoList();
        List<TravelApplyInfo> travelApplyInfoSaveList = travelApplyInfoList.stream()
                .peek(item -> {
                    item.setBaseInfoId(selfOrderSaveBo.getGoodsId());
                    item.setTimePeriodId(selfOrderSaveBo.getTimePeriodId());
                    item.setOrderId(order.getId());
                    item.setUserId(selfOrderSaveBo.getUserId());
                })
                .collect(Collectors.toList());

        travelApplyInfoService.saveBatch(travelApplyInfoSaveList);
        return Result.success(order);
    }

    /**
     * 校验报名信息
     * @param travelApplyInfoList
     */
    private void checkApplyInfo(List<TravelApplyInfo> travelApplyInfoList) {
        for (TravelApplyInfo travelApplyInfo : travelApplyInfoList) {
//            if (Objects.isNull(travelApplyInfo.getBaseInfoId())) {
//                throw new SqxException("请选择旅游信息");
//            }
//
//            if (Objects.isNull(travelApplyInfo.getTimePeriodId())) {
//                throw new SqxException("请选择旅游时间段");
//            }

            if (StringUtils.isBlank(travelApplyInfo.getUserName())) {
                throw new SqxException("报名人姓名不能为空");
            }

            if (StringUtils.isBlank(travelApplyInfo.getIdCard())) {
                throw new SqxException("报名人身份证号不能为空");
            }
        }

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result update(SelfOrderUpdateBo selfOrderUpdateBo) {
        checkApplyInfo(selfOrderUpdateBo.getTravelApplyInfoList());

        SelfOrder order = selfOrderService.getById(selfOrderUpdateBo.getOrderId());
        if (Objects.isNull(order)) {
            throw new SqxException("订单信息不存在");
        }

        UpdateWrapper<SelfOrder> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SelfOrder::getId, selfOrderUpdateBo.getOrderId())
                .set(Objects.nonNull(selfOrderUpdateBo.getUserId()), SelfOrder::getUserId, selfOrderUpdateBo.getUserId())
                .set(StringUtils.isNotBlank(selfOrderUpdateBo.getMobile()), SelfOrder::getMobile, selfOrderUpdateBo.getMobile());
        selfOrderService.update(new SelfOrder(), updateWrapper);

        // 修改报名人信息
        if (CollectionUtils.isNotEmpty(selfOrderUpdateBo.getTravelApplyInfoList())) {
            // 删除旧的报名信息
            travelApplyInfoService.remove(new QueryWrapper<TravelApplyInfo>()
                    .lambda()
                    .eq(TravelApplyInfo::getOrderId, selfOrderUpdateBo.getOrderId())
            );

            // 保存新的报名信息
            travelApplyInfoService.saveBatch(selfOrderUpdateBo.getTravelApplyInfoList());
        }

        return Result.success();
    }

    @Override
    public Result page(Integer page, Integer limit, Long userId, Integer status) {
        Page<SelfOrder> initPage = PageUtil.initPage(page, limit);
        QueryWrapper<SelfOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(SelfOrder::getUserId, userId)
                .eq(Objects.nonNull(status), SelfOrder::getStatus, status)
                .orderByDesc(SelfOrder::getCreateTime);

        Page<SelfOrder> selfOrderPage = selfOrderService.page(initPage, queryWrapper);
        List<SelfOrderInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(selfOrderPage.getRecords())) {
            for (SelfOrder order : selfOrderPage.getRecords()) {
                SelfOrderInfoVo vo = new SelfOrderInfoVo();
                BeanUtils.copyProperties(order, vo);

                // 团游信息
                TravelBaseInfo travelBaseInfo = travelBaseInfoService.getById(order.getGoodsId());
                vo.setTravelBaseInfo(travelBaseInfo);

                // 旅游时间段信息
                TravelTimePeriod travelTimePeriod = travelTimePeriodService.getById(order.getTimePeriodId());
                vo.setTravelTimePeriod(travelTimePeriod);

                // 报名人信息
                List<TravelApplyInfo> travelApplyInfoList = getTravelApplyList(order.getId());
                vo.setTravelApplyInfoList(travelApplyInfoList);
                voList.add(vo);

                // 支付方式
                PayDetails payDetails = payDetailsService.getByOrderNo(order.getOrderNum());
                if (Objects.nonNull(payDetails)) {
                    vo.setPayWay(Integer.valueOf(payDetails.getPlatform()));
                    vo.setPayTime(payDetails.getPayTime());
                }
            }
        }

        IPage<SelfOrderInfoVo> voIPage = PageUtil.copyPage(selfOrderPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result info(Long userId, Long orderId) {
        SelfOrderInfoVo vo = new SelfOrderInfoVo();
        QueryWrapper<SelfOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(SelfOrder::getUserId, userId)
                .eq(SelfOrder::getId, orderId);

        SelfOrder order = selfOrderService.getOne(queryWrapper);
        if (Objects.isNull(order)) {
            throw new SqxException("订单信息不存在");
        }
        BeanUtils.copyProperties(order, vo);

        // 团游信息
        TravelBaseInfo travelBaseInfo = travelBaseInfoService.getById(order.getGoodsId());
        vo.setTravelBaseInfo(travelBaseInfo);

        // 旅游时间段信息
        TravelTimePeriod travelTimePeriod = travelTimePeriodService.getById(order.getTimePeriodId());
        vo.setTravelTimePeriod(travelTimePeriod);

        // 报名人信息
        List<TravelApplyInfo> travelApplyInfoList = getTravelApplyList(order.getId());
        vo.setTravelApplyInfoList(travelApplyInfoList);

        return Result.success(vo);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result cancel(Long orderId) {
        SelfOrderServiceImpl currentProxy = (SelfOrderServiceImpl) AopContext.currentProxy();

        SelfOrder order = selfOrderService.getById(orderId);
        if (Objects.isNull(order)) {
            throw new SqxException("订单信息不存在");
        }

        if (Objects.equals(OrderStatus.WAIT.code(), order.getStatus())) {
            // 更新订单状态
            currentProxy.updateOrderStatus(order.getId(), OrderStatus.CANCEL.code());

            // 删除报名信息
            QueryWrapper<TravelApplyInfo> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(TravelApplyInfo::getOrderId, orderId);
            travelApplyInfoService.remove(queryWrapper);

            // 优惠券
            if (order.getUserCouponsId() != null) {
                couponUserService.update(new TbCouponUser(), new LambdaUpdateWrapper<TbCouponUser>()
                        .eq(TbCouponUser::getUserId, order.getUserId())
                        .eq(TbCouponUser::getCouponId, order.getUserCouponsId())
                        .set(TbCouponUser::getStatus, 0)
                );
            }

            // 处理积分抵扣
            if (Objects.nonNull(order.getPoints()) && order.getPoints() > 0) {
                // 扣除用户积分
                userDao.incrPoints(order.getUserId(), order.getPoints());

                // 保存积分记录
                iUserPointsDetailService.cancelOrderPoints(order.getUserId(), order.getPoints());
            }
        } else if (Objects.equals(OrderStatus.PAYED.code(), order.getStatus())) {
            TravelTimePeriod travelTimePeriod = travelTimePeriodService.getOne(new LambdaQueryWrapper<TravelTimePeriod>()
                    .eq(TravelTimePeriod::getId, order.getTimePeriodId())
            );
            if (Objects.isNull(travelTimePeriod)) {
                throw new BizException("旅游时间段不存在");
            }

            // 违约金利率
            BigDecimal rate = iBreachPolicyService.getRate(1, travelTimePeriod.getStartTime());

            // 违约金
            BigDecimal policyAmount = order.getPayMoney().multiply(rate);

            // 退款金额
            BigDecimal refundAmount = order.getPayMoney().subtract(policyAmount);

            // 退款
            PayDetails payDetails = payDetailsService.getOne(new LambdaQueryWrapper<PayDetails>()
                    .eq(PayDetails::getOrderNo, order.getOrderNum())
            );
            if (Objects.isNull(payDetails)) {
                throw new BizException("支付信息不存在, 无法退款");
            }

            // 根据支付渠道退款
            switch (PlatformEnum.fromCode(payDetails.getPlatform())) {
                case WX:
                    wxPayService.refund(payDetails.getOrderNo(), payDetails.getAmount(), refundAmount);
                    break;
                case ALI:
                    alipayService.refund(payDetails.getOrderNo(), refundAmount);
                    break;
                case LOCAL:
                    localpayService.refund(payDetails.getOrderNo(), refundAmount);
                    break;
                default:
                    throw new BizException("退款失败");
            }

            // 更新订单状态
            currentProxy.updateOrderStatus(order.getId(), OrderStatus.CANCEL.code());

            // 删除报名信息
            QueryWrapper<TravelApplyInfo> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(TravelApplyInfo::getOrderId, orderId);
            travelApplyInfoService.remove(queryWrapper);

            // 通知商家
            iNotifyService.userCancelOrder(order.getOrderNum(), order.getGoodsId());
        } else {
            throw new SqxException("当前订单不可取消");
        }
        return Result.success();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result changePay(Long orderId) {
        SelfOrderServiceImpl currentProxy = (SelfOrderServiceImpl) AopContext.currentProxy();

        // 1.获取订单信息
        SelfOrder order = selfOrderService.getById(orderId);
        if (Objects.isNull(order)) {
            throw new SqxException("订单信息不存在");
        }
        if (Objects.isNull(order.getPayableAmount()) || order.getPayableAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new SqxException("商品价格异常，请重新下单或更换商品！");
        }

        // 2. 获取团游信息
        TravelBaseInfo travelBaseInfo = travelBaseInfoService.getById(order.getGoodsId());
        if (Objects.isNull(travelBaseInfo)) {
            throw new SqxException("团游不存在");
        }
        if (Objects.equals(TravelBaseInfoStatus.DISABLE.code(), travelBaseInfo.getStatus())) {
            throw new SqxException("团游已下架");
        }

        // 3. 获取用户信息
        UserEntity userInfo = userService.getById(order.getUserId());
        if (Objects.isNull(userInfo)) {
            throw new SqxException("用户异常");
        }
        if (2 == userInfo.getStatus()) {
            throw new SqxException("用户状态异常");
        }

        // 用户钱包信息
        UserMoney userMoney = userMoneyService.getUserMoneyByUserId(userInfo.getUserId());
        if (userMoney.getMoney().compareTo(order.getPayableAmount()) < 0) {
            throw new SqxException("钱包余额不足");
        }

        // 扣除用户零钱
        userMoneyService.updateMoney(UserMoneyType.DEDUCT.code(), userInfo.getUserId(), order.getPayableAmount());
        // 保存零钱减少明细
        currentProxy.saveUserMoneyDetails(order);

        //4.支付成功处理订单
        order.setPayWay(6); //3零钱支付
        order.setStatus(OrderStatus.PAYED.code()); //已付款
        order.setSecretKey(getSecretKey());
        order.setPayTime(LocalDateTime.now()); //设置支付时间
        order.setPayMoney(order.getPayableAmount());

        selfOrderService.updateById(order);
        return Result.success();
    }

    @Override
    public Result checkPay(Long orderId) {
        SelfOrder order = selfOrderService.getById(orderId);
        if (Objects.nonNull(order) && Objects.equals(OrderStatus.PAYED.code(), order.getStatus())) {
            return Result.success(order);
        }

        return Result.failed(-1, "未支付");
    }

    @Override
    public Result pay(OrderPayBo orderPayBo) {
//        SelfOrder order = selfOrderService.getById(orderPayBo.getOrderId());
//        if (Objects.isNull(order)) {
//            throw new SqxException("订单信息不存在");
//        }
//
//        if (!Objects.equals(order.getStatus(), OrderStatus.WAIT.code())) {
//            throw new SqxException("订单不能支付");
//        }
//
//        // 获取用户信息
//        UserEntity userEntity = userService.getById(orderPayBo.getUserId());
//        if (Objects.isNull(userEntity)) {
//            throw new SqxException("用户信息不存在");
//        }
//
//        // 拉起支付
//        IPaymentStrategy paymentStrategy = PaymentFactory.getPaymentStrategy(orderPayBo.getPayWay());
//        PaymentContext paymentContext = new PaymentContext(paymentStrategy);
//
//        PaymentParam paymentParam = new PaymentParam();
//        paymentParam.setOrderId(orderPayBo.getOrderId());
//        paymentParam.setUserId(orderPayBo.getUserId());
//        paymentParam.setPayWay(orderPayBo.getPayWay());
//        return paymentContext.executePayment(paymentParam);
        return null;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result verify(OrderVerifyBo orderVerifyBo) {
        // 根据订单号获取订单信息
        SelfOrder order = getOrderByOrderNo(orderVerifyBo.getOrderNo());
        if (Objects.isNull(order)) {
            throw new SqxException("订单信息不存在");
        }

        if (!Objects.equals(OrderStatus.PAYED.code(), order.getStatus())) {
            throw new SqxException("订单状态异常，不能核销");
        }

        order.setStatus(OrderStatus.VERIFY.code());
        order.setVerifyStatus(VerifyStatus.WAIT.getCode());
        order.setVerifyTime(LocalDateTime.now());
        selfOrderService.updateById(order);

        // 订单完成后分拥
        iReferralUserCommissionService.computeOrderCommission(order.getUserId(), order.getId(), order.getPayMoney());

        return Result.success();
    }

    @Override
    public void comment(Long orderId) {
        SelfOrder order = selfOrderService.getById(orderId);
        if (Objects.isNull(order)) {
            throw new BizException("订单信息为空");
        }

        order.setIsComment(2);
        selfOrderService.updateById(order);
    }

    @Override
    public Result<IPage<OrderAdminPageVo>> adminPage(OrderAdminPageBo orderAdminPageBo) {
        Page<SelfOrder> initPage = PageUtil.initPage(orderAdminPageBo.getPage(), orderAdminPageBo.getLimit());

        IPage<OrderAdminPageVo> voIPage = selfOrderService.adminPage(initPage, orderAdminPageBo);
        return Result.success(voIPage);
    }

    @Override
    public Result shopCancel(ShopCancelOrderBo shopCancelOrderBo) {
        SelfOrderServiceImpl currentProxy = (SelfOrderServiceImpl) AopContext.currentProxy();

        for (Long orderId : shopCancelOrderBo.getOrderIds()) {
            SelfOrder order = selfOrderService.getById(orderId);
            if (Objects.isNull(order)) {
                log.error("订单不存在, orderId={}", orderId);
                continue;
            }

            if (!Objects.equals(OrderStatus.PAYED.code(), order.getStatus())) {
                log.error("当前订单不能取消, orderId={}", orderId);
                throw new BizException("当前订单不能取消");
            }

            // 优惠券
            if (order.getUserCouponsId() != null) {
                couponUserService.update(new TbCouponUser(), new LambdaUpdateWrapper<TbCouponUser>()
                        .eq(TbCouponUser::getUserId, order.getUserId())
                        .eq(TbCouponUser::getCouponId, order.getUserCouponsId())
                        .set(TbCouponUser::getStatus, 0)
                );
            }

            // 处理积分抵扣
            if (Objects.nonNull(order.getPoints()) && order.getPoints() > 0) {
                // 扣除用户积分
                userDao.incrPoints(order.getUserId(), order.getPoints());

                // 保存积分记录
                iUserPointsDetailService.cancelOrderPoints(order.getUserId(), order.getPoints());
            }

            TravelTimePeriod travelTimePeriod = travelTimePeriodService.getOne(new LambdaQueryWrapper<TravelTimePeriod>()
                    .eq(TravelTimePeriod::getId, order.getTimePeriodId())
            );
            if (Objects.isNull(travelTimePeriod)) {
                throw new BizException("旅游时间段不存在");
            }

            // 用户退款
            PayDetails payDetails = payDetailsService.getOne(new LambdaQueryWrapper<PayDetails>()
                    .eq(PayDetails::getOrderNo, order.getOrderNum())
            );
            if (Objects.isNull(payDetails)) {
                log.error("无法退款, 用户未支付订单, orderId={}", orderId);
                continue;
            }

            // 根据支付渠道退款
            switch (PlatformEnum.fromCode(payDetails.getPlatform())) {
                case WX:
                    wxPayService.refund(payDetails.getOrderNo(), payDetails.getAmount(), payDetails.getAmount());
                    break;
                case ALI:
                    alipayService.refund(payDetails.getOrderNo(), payDetails.getAmount());
                    break;
                case LOCAL:
                    localpayService.refund(payDetails.getOrderNo(), payDetails.getAmount());
                    break;
                default:
                    throw new BizException("退款失败");
            }

            // 更新订单状态
            currentProxy.updateOrderStatus(order.getId(), OrderStatus.CANCEL.code());

            // 赔款
            currentProxy.compensation(shopCancelOrderBo.getUserId(), travelTimePeriod.getStartTime(), order.getPayMoney(), order.getUserId(), order.getOrderNum());

            // 删除报名信息
            QueryWrapper<TravelApplyInfo> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(TravelApplyInfo::getOrderId, orderId);
            travelApplyInfoService.remove(queryWrapper);

            // 通知用户
            iNotifyService.shopCancelOrder(order.getOrderNum(), order.getGoodsId(), order.getUserId());
        }

        return Result.success();
    }

    /**
     * 商家取消订单赔款
     * @param shopUserId 商家用户ID
     * @param startTime 旅游开始时间
     * @param orderAmount 订单金额
     * @param userId 订单用户
     * @param orderNo 订单编号
     */
    @Transactional(rollbackFor = Exception.class)
    public void compensation(Long shopUserId, LocalDateTime startTime, BigDecimal orderAmount, Long userId, String orderNo) {
        // 获取违约金利率和金额
        BigDecimal rate = iBreachPolicyService.getRate(2, startTime);
        BigDecimal policyAmount = orderAmount.multiply(rate);

        // 获取商家信息
        UserEntity shopUser = userService.getById(shopUserId);
        if (Objects.isNull(shopUser)) {
            throw new BizException("发布人信息不存在");
        }

        // 获取商家钱包
        UserMoney shopUserMoney = userMoneyService.getUserMoneyByUserId(shopUserId);
        if (Objects.isNull(shopUserMoney)) {
            throw new BizException("发布人钱包不存在");
        }

        // 初始化实际从钱包扣除的金额
        BigDecimal walletDeductAmount;
        BigDecimal depositDeductAmount = policyAmount; // 默认全部从保证金扣

        // 判断保证金是否足够
        if (shopUser.getDeposit().compareTo(policyAmount) < 0) {
            // 保证金不足，需从钱包补足
            walletDeductAmount = policyAmount.subtract(shopUser.getDeposit());
            depositDeductAmount = depositDeductAmount.subtract(walletDeductAmount);

            // 如果钱包余额也不足，则全部扣光钱包，并更新待扣保证金为剩余部分
            if (shopUserMoney.getMoney().compareTo(walletDeductAmount) < 0) {
                walletDeductAmount = shopUserMoney.getMoney(); // 只能扣这么多
                depositDeductAmount = policyAmount.subtract(walletDeductAmount); // 剩余从保证金扣

                // 下架所有旅游商品
                travelBaseInfoService.downShopBaseInfo(shopUserId);

                // 通知商家
                iNotifyService.downBaseInfo(shopUserId);
            }
        } else {
            // 保证金足够，钱包不扣
            walletDeductAmount = BigDecimal.ZERO;
        }

        // 执行钱包扣款
        if (walletDeductAmount.compareTo(BigDecimal.ZERO) > 0) {
            userMoneyService.decr(shopUserId, walletDeductAmount);
            saveUserMoneyDetails(shopUserId, 2, walletDeductAmount, "违约赔付", orderNo);
        }

        // 执行保证金扣款
        userService.decrDeposit(shopUserId, depositDeductAmount);
        depositTransactionService.saveDecrDeposit(shopUserId, depositDeductAmount, orderNo);

        // 给用户打款
        userMoneyService.incr(userId, policyAmount);
        saveUserMoneyDetails(userId, 1, policyAmount, "商家违约赔付", orderNo);
    }

    // 不能加 @Transactional，否则破坏主事务
    private void saveUserMoneyDetails(Long userId, int type, BigDecimal money, String title, String orderNo) {
        UserMoneyDetails detail = new UserMoneyDetails();
        detail.setUserId(userId);
        detail.setType(type);
        detail.setState(2);
        detail.setMoney(money);
        detail.setTitle(title);
        detail.setContent(String.format("%s, 金额: [%s], 订单号: [%s]", title, money.setScale(2, RoundingMode.UP), orderNo));
        userMoneyDetailsService.save(detail);
    }

    private SelfOrder getOrderByOrderNo(String orderNo) {
        QueryWrapper<SelfOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SelfOrder::getOrderNum, orderNo);

        return selfOrderService.getOne(queryWrapper);
    }

    public String getSecretKey() {
        Date date = new Date();
        String newString = String.format("%0" + 4 + "d", (int) ((Math.random() * 9 + 1) * 1000));
        SimpleDateFormat sdf = new SimpleDateFormat("yyMMddHHmmss");
        String format = sdf.format(date);
        return newString + format;
    }

    @Transactional(rollbackFor = Exception.class)
    public void saveUserMoneyDetails(SelfOrder order) {
        UserMoneyDetails moneyDetails = new UserMoneyDetails();
        moneyDetails.setUserId(order.getUserId());
        moneyDetails.setType(UserMoneyType.DEDUCT.code()); //减少
        moneyDetails.setTitle("商品付款，订单号：" + order.getOrderNum());
        moneyDetails.setContent(order.getTitle());
        moneyDetails.setMoney(order.getPayableAmount());

        userMoneyDetailsService.save(moneyDetails);
    }

    /**
     * 更新订单状态
     * @param id
     * @param status
     */
    @Transactional(rollbackFor = Exception.class)
    public void updateOrderStatus(Long id, Integer status) {
        UpdateWrapper<SelfOrder> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(SelfOrder::getId, id)
                .set(SelfOrder::getStatus, status);

        selfOrderService.update(new SelfOrder(), updateWrapper);
    }

    /**
     * 报名信息列表
     * @param orderId 订单id
     * @return
     */
    private List<TravelApplyInfo> getTravelApplyList(Long orderId) {
        QueryWrapper<TravelApplyInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TravelApplyInfo::getOrderId, orderId);

        return travelApplyInfoService.list(queryWrapper);
    }

    /**
     * 生成订单编号
     * @return
     */
    private String getGeneralOrder() {
        Date date = new Date();
        String newString = String.format("%0" + 4 + "d", (int) ((Math.random() * 9 + 1) * 1000));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String format = sdf.format(date);
        return format + newString;
    }
}
