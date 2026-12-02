package com.sqx.travel.scheduled;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.sqx.common.redis.utils.ConfigUtil;
import com.sqx.domain.repository.entity.app.UserMoneyDetails;
import com.sqx.domain.repository.entity.travel.*;
import com.sqx.domain.repository.mapper.app.UserDao;
import com.sqx.domain.repository.service.sys.CommonInfoService;
import com.sqx.domain.repository.service.sys.IUserMoneyDetailsService;
import com.sqx.domain.repository.service.sys.IUserMoneyService;
import com.sqx.domain.repository.service.travel.*;
import com.sqx.travel.order.enums.OrderStatus;
import com.sqx.travel.order.enums.VerifyStatus;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/12/15
 * <p>
 * 订单定时任务
 */
@Slf4j
@Component
public class OrderScheduled {

    @Resource
    private ISelfOrderService orderService;
    @Resource
    private CommonInfoService commonInfoService;
    @Resource
    private ITravelBaseInfoService iTravelBaseInfoService;
    @Resource
    private IUserMoneyService iUserMoneyService;
    @Resource
    private IUserMoneyDetailsService iUserMoneyDetailsService;
    @Resource
    private ITravelTimePeriodService iTravelTimePeriodService;
    @Resource
    private ITravelApplyInfoService iTravelApplyInfoService;
    @Resource
    private ITbCouponUserService couponUserService;
    @Resource
    private UserDao userDao;
    @Resource
    private IUserPointsDetailService iUserPointsDetailService;

    /**
     * 超时未支付
     */
    @Scheduled(cron = "0 */5 * * * *")
    public void timeout() {
        log.debug("检测超时订单");
        String timeout = commonInfoService.getCommonValue(445);

        // 超时要删掉报名人
        List<SelfOrder> orders = orderService.list(new LambdaQueryWrapper<SelfOrder>()
                .eq(SelfOrder::getStatus, OrderStatus.WAIT.code())
                .lt(SelfOrder::getCreateTime, LocalDateTime.now().minusMinutes(Long.parseLong(timeout)))
        );

        if (CollectionUtils.isEmpty(orders)) {
            return;
        }

        for (SelfOrder order : orders) {
            iTravelApplyInfoService.remove(new LambdaQueryWrapper<TravelApplyInfo>()
                    .eq(TravelApplyInfo::getOrderId, order.getId())
            );

            orderService.update(new SelfOrder(), new LambdaUpdateWrapper<SelfOrder>()
                    .eq(SelfOrder::getStatus, OrderStatus.WAIT.code())
                    .lt(SelfOrder::getCreateTime, LocalDateTime.now().minusMinutes(Long.parseLong(timeout)))
                    .set(SelfOrder::getStatus, OrderStatus.TIMEOUT.code())
            );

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
        }
    }

    /**
     * 自动核销
     */
    @Scheduled(cron = "0 */5 * * * *")
    public void autoVerify() {
        log.debug("开始自动核销");
        orderService.autoVerify();
    }

    /**
     * 结算金额
     */
    @Scheduled(cron = "0 */5 * * * *")
    public void settlement() {
        log.debug("开始结算");

        String day = ConfigUtil.getConfigValue("452");

        // 结算此时间之前订单
        LocalDateTime settlementTime = LocalDateTime.now().minusDays(Integer.parseInt(day));

        // 待结算订单
        List<SelfOrder> settlementOrders = orderService.list(new LambdaQueryWrapper<SelfOrder>()
                .eq(SelfOrder::getVerifyStatus, VerifyStatus.WAIT.getCode())
                .le(SelfOrder::getVerifyTime, settlementTime)
        );

        if (CollectionUtils.isEmpty(settlementOrders)) {
            log.debug("本次没有待结算订单");
            return;
        }

        for (SelfOrder order : settlementOrders) {
            TravelBaseInfo travelBaseInfo = iTravelBaseInfoService.getById(order.getGoodsId());
            if (Objects.isNull(travelBaseInfo)) {
                log.error("旅游信息不存在，停止结算, 订单编号: {}", order.getOrderNum());
                continue;
            }

            iUserMoneyService.incr(travelBaseInfo.getPublisherId(), order.getPayMoney());

            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(travelBaseInfo.getPublisherId());
            userMoneyDetails.setMoney(order.getPayMoney());
            userMoneyDetails.setType(1);
            userMoneyDetails.setState(2);
            userMoneyDetails.setTitle("订单结算");
            userMoneyDetails.setContent(String.format("订单【%s】结算, 金额【%s】", order.getOrderNum(), order.getPayMoney()));
            iUserMoneyDetailsService.save(userMoneyDetails);

            // 更新订单状态
            order.setVerifyStatus(VerifyStatus.SETTLED.getCode());
            order.setSettlementTime(LocalDateTime.now());
            orderService.updateById(order);
        }
    }

    /**
     * 过期时间段
     */
    @Scheduled(cron = "0 */5 * * * *")
    public void expireTimePeriod() {
        log.debug("检测过期时间段");

        iTravelTimePeriodService.update(new TravelTimePeriod(), new LambdaUpdateWrapper<TravelTimePeriod>()
                .eq(TravelTimePeriod::getStatus, 1)
                .lt(TravelTimePeriod::getStartTime, LocalDateTime.now())
                .set(TravelTimePeriod::getStatus, 2)
        );
    }
}
