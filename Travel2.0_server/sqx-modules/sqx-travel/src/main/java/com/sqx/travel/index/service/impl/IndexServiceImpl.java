package com.sqx.travel.index.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.domain.travel.RechargeRecordBo;
import com.sqx.domain.repository.domain.travel.RechargeRecordVo;
import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.sys.CashOut;
import com.sqx.domain.repository.entity.sys.PayDetails;
import com.sqx.domain.repository.entity.travel.SelfOrder;
import com.sqx.domain.repository.entity.travel.TravelBaseInfo;
import com.sqx.domain.repository.entity.travel.TravelFirm;
import com.sqx.domain.repository.entity.travel.TravelTalk;
import com.sqx.domain.repository.mapper.sys.PayDetailsMapper;
import com.sqx.domain.repository.service.sys.ICashOutService;
import com.sqx.domain.repository.service.sys.IUserService;
import com.sqx.domain.repository.service.travel.ISelfOrderService;
import com.sqx.domain.repository.service.travel.ITravelBaseInfoService;
import com.sqx.domain.repository.service.travel.ITravelFirmService;
import com.sqx.domain.repository.service.travel.ITravelTalkService;
import com.sqx.travel.index.domain.bo.LineStatisticsBO;
import com.sqx.travel.index.domain.bo.StatisticsBo;
import com.sqx.travel.index.domain.vo.*;
import com.sqx.travel.index.service.IndexService;
import com.sqx.travel.order.enums.OrderStatus;
import com.sqx.travel.pay.enums.BusinessType;
import com.sqx.travel.pay.enums.PlatformEnum;
import com.sqx.travel.utils.DateUtil;
import com.sqx.travel.utils.model.StartAndEndTime;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2025/9/30
 */
@Service
public class IndexServiceImpl implements IndexService {

    @Resource
    private PayDetailsMapper payDetailsMapper;
    @Resource
    private IUserService iUserService;
    @Resource
    private ISelfOrderService iSelfOrderService;
    @Resource
    private ICashOutService iCashOutService;
    @Resource
    private ITravelBaseInfoService iTravelBaseInfoService;
    @Resource
    private ITravelTalkService iTravelTalkService;
    @Resource
    private ITravelFirmService iTravelFirmService;

    @Override
    public RechargeStatisticsVo rechargeStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange(statisticsBo.getFindDate(), statisticsBo.getFindType());

        LambdaQueryWrapper<PayDetails> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(PayDetails::getBusinessType, BusinessType.RECHARGE.getCode())
                .between(PayDetails::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime());
        List<PayDetails> payDetailsList = payDetailsMapper.selectList(queryWrapper);

        Map<String, BigDecimal> platformMap = payDetailsList.stream()
                .collect(Collectors.groupingBy(PayDetails::getPlatform,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                PayDetails::getAmount,
                                BigDecimal::add
                        )
                ));

        BigDecimal totalAmount = BigDecimal.ZERO;
        List<RechargeStatisticsVo.RechargeStatistics> rechargeStatisticsList = new ArrayList<>();
        for (String code : PlatformEnum.allCode()) {
            RechargeStatisticsVo.RechargeStatistics rechargeStatistics = new RechargeStatisticsVo.RechargeStatistics();
            rechargeStatistics.setCode(code);
            rechargeStatistics.setDesc(PlatformEnum.getDescByCode(code));
            rechargeStatistics.setAmount(platformMap.getOrDefault(code, BigDecimal.ZERO));

            rechargeStatisticsList.add(rechargeStatistics);
            totalAmount = totalAmount.add(rechargeStatistics.getAmount());
        }

        RechargeStatisticsVo vo = new RechargeStatisticsVo();
        vo.setRechargeRecords(rechargeStatisticsList);
        vo.setTotalAmount(totalAmount);
        return vo;
    }

    @Override
    public IPage<RechargeRecordVo> rechargeRecord(RechargeRecordBo rechargeRecordBo) {
        Page<PayDetails> initPage = PageUtil.initPage(rechargeRecordBo.getPage(), rechargeRecordBo.getLimit());

        IPage<RechargeRecordVo> voIPage = payDetailsMapper.rechargeRecord(initPage, rechargeRecordBo);
        return voIPage;
    }

    @Override
    public IndexStatisticsVo indexStatistics() {
        Long totalUserCount = getTotalUserCount();
        Long todayUserCount = getTodayUserCount();
        Long monthUserCount = getMonthUserCount();
        Long yearUserCount = getYearUserCount();

        Long dayOrderCount = getDayOrderCount();
        BigDecimal dayAmount = getDayAmount();
        BigDecimal monthAmount = getMonthAmount();
        BigDecimal yearAmount = getYearAmount();

        IndexStatisticsVo vo = new IndexStatisticsVo();
        vo.setTotalUserCount(totalUserCount);
        vo.setTodayUserCount(todayUserCount);
        vo.setMonthUserCount(monthUserCount);
        vo.setYearUserCount(yearUserCount);
        vo.setDayOrderCount(dayOrderCount);
        vo.setDayAmount(dayAmount);
        vo.setMonthAmount(monthAmount);
        vo.setYearAmount(yearAmount);

        return vo;
    }

    @Override
    public UserStatisticsVo userStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange(statisticsBo.getFindDate(), statisticsBo.getFindType());

        Long totalUserCount = getUserCount(statisticsBo.getStartTime(), statisticsBo.getEndTime());

        UserStatisticsVo vo = new UserStatisticsVo();
        vo.setTotalCount(totalUserCount);
        return vo;
    }

    @Override
    public OrderStatisticsVo orderStatistics(StatisticsBo statisticsBo) {
        List<SelfOrder> orderList = iSelfOrderService.list();

        Map<Integer, Long> map = orderList.stream().collect(Collectors.groupingBy(SelfOrder::getStatus, Collectors.counting()));

        Long totalCount = 0L;
        List<OrderStatisticsVo.OrderStatistics> orderStatisticsList = new ArrayList<>();
        for (Integer status : OrderStatus.allStatus()) {
            OrderStatisticsVo.OrderStatistics orderStatistics = new OrderStatisticsVo.OrderStatistics();
            orderStatistics.setStatus(status);
            orderStatistics.setDesc(OrderStatus.getDescByCode(status));

            orderStatistics.setCount(map.getOrDefault(status, 0L));

            orderStatisticsList.add(orderStatistics);
            totalCount += orderStatistics.getCount();
        }

        OrderStatisticsVo vo = new OrderStatisticsVo();
        vo.setOrderStatisticsList(orderStatisticsList);
        vo.setTotalCount(totalCount);
        return vo;
    }

    @Override
    public CashoutStatisticsVo cashOutStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange(statisticsBo.getFindDate(), statisticsBo.getFindType());

        LambdaQueryWrapper<CashOut> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(CashOut::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime());

        List<CashOut> cashOutList = iCashOutService.list(queryWrapper);
        BigDecimal totalAmount = cashOutList.stream().map(CashOut::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);

        Long totalCount = (long) cashOutList.size();

        Long waitCount = cashOutList.stream().filter(item -> Objects.equals(0, item.getState())).count();

        CashoutStatisticsVo vo = new CashoutStatisticsVo();
        vo.setTotalAmount(totalAmount);
        vo.setTotalCount(totalCount);
        vo.setWaitCount(waitCount);
        return vo;
    }

    @Override
    public ProductStatisticsVo productStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange(statisticsBo.getFindDate(), statisticsBo.getFindType());

        Long baseInfoCount = countBaseInfo(statisticsBo.getStartTime(), statisticsBo.getEndTime(), null);
        Long overseasCount = countBaseInfo(statisticsBo.getStartTime(), statisticsBo.getEndTime(), 2);
        Long domesticCount = countBaseInfo(statisticsBo.getStartTime(), statisticsBo.getEndTime(), 1);

        ProductStatisticsVo vo = new ProductStatisticsVo();
        vo.setBaseInfoCount(baseInfoCount);
        vo.setOverseasCount(overseasCount);
        vo.setDomesticCount(domesticCount);

        return vo;
    }

    @Override
    public UserLineVO userLine(LineStatisticsBO lineStatisticsBO) {
        List<LocalDate> dateRanges = DateUtil.dateRange(lineStatisticsBO.getStartTime(), lineStatisticsBO.getEndTime());

        List<Map<String, Object>> maps = iUserService.getBaseMapper().selectMaps(new QueryWrapper<UserEntity>()
                .select("DATE_FORMAT(create_time, '%Y-%m-%d') as dayStr", "COUNT(*) as cnt")
                .ge("create_time", lineStatisticsBO.getStartTime().atStartOfDay())
                .le("create_time", lineStatisticsBO.getEndTime().atTime(LocalTime.MAX))
                .groupBy("DATE_FORMAT(create_time, '%Y-%m-%d')")
                .orderByAsc("dayStr")
        );

        List<UserLineVO.UserLine> userLines = maps.stream().map(map -> {
            UserLineVO.UserLine dto = new UserLineVO.UserLine();
            dto.setDayStr((String) map.get("dayStr"));
            dto.setCnt(Math.toIntExact((Long) map.get("cnt")));
            return dto;
        }).collect(Collectors.toList());

        Map<String, Integer> userLineMap = userLines.stream()
                .collect(Collectors.toMap(
                        UserLineVO.UserLine::getDayStr,
                        UserLineVO.UserLine::getCnt
                ));

        List<String> xdates = new ArrayList<>();
        List<Integer> seriesData = new ArrayList<>();
        for (LocalDate date : dateRanges) {
            xdates.add(date.toString());
            seriesData.add(userLineMap.getOrDefault(date.toString(), 0));
        }

        UserLineVO vo = new UserLineVO();
        vo.setXDate(xdates);
        vo.setSeries(seriesData);
        return vo;
    }

    @Override
    public OrderLineVO orderLine(LineStatisticsBO lineStatisticsBO) {
        List<SelfOrder> orders = listOrder(lineStatisticsBO.getStartTime().atStartOfDay(), lineStatisticsBO.getEndTime().atTime(LocalTime.MAX));
        List<LocalDate> rangeDates = DateUtil.dateRange(lineStatisticsBO.getStartTime(), lineStatisticsBO.getEndTime());

        Map<LocalDate, Map<Integer, Long>> statMap = orders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getCreateTime().toLocalDate(),
                        Collectors.groupingBy(
                                SelfOrder::getStatus,
                                Collectors.counting()
                        )
                ));

        OrderLineVO vo = new OrderLineVO();
        List<String> xdates = new ArrayList<>();
        List<Long> totals = new ArrayList<>();
        List<Long> waitCounts = new ArrayList<>();
        List<Long> payedCounts = new ArrayList<>();
        List<Long> shippedCounts = new ArrayList<>();
        List<Long> receivedCounts = new ArrayList<>();
        List<Long> cancelCounts = new ArrayList<>();
        List<Long> beingRefundCounts = new ArrayList<>();
        List<Long> refundedCounts = new ArrayList<>();
        List<Long> refuseRefundCounts = new ArrayList<>();
        List<Long> groupingCounts = new ArrayList<>();
        List<Long> evaluatedCounts = new ArrayList<>();
        List<Long> verifyCounts = new ArrayList<>();
        List<Long> timeoutCounts = new ArrayList<>();

        for (LocalDate date : rangeDates) {
            xdates.add(date.toString());

            Map<Integer, Long> statusCounts = statMap.getOrDefault(date, new HashMap<>());

            waitCounts.add(statusCounts.getOrDefault(OrderStatus.WAIT.code(), 0L));
            payedCounts.add(statusCounts.getOrDefault(OrderStatus.PAYED.code(), 0L));
            shippedCounts.add(statusCounts.getOrDefault(OrderStatus.SHIPPED.code(), 0L));
            receivedCounts.add(statusCounts.getOrDefault(OrderStatus.RECEIVED.code(), 0L));
            cancelCounts.add(statusCounts.getOrDefault(OrderStatus.CANCEL.code(), 0L));
            beingRefundCounts.add(statusCounts.getOrDefault(OrderStatus.BEING_REFUND.code(), 0L));
            refundedCounts.add(statusCounts.getOrDefault(OrderStatus.REFUNDED.code(), 0L));
            refuseRefundCounts.add(statusCounts.getOrDefault(OrderStatus.REFUSE_REFUND.code(), 0L));
            groupingCounts.add(statusCounts.getOrDefault(OrderStatus.GROUPING.code(), 0L));
            evaluatedCounts.add(statusCounts.getOrDefault(OrderStatus.EVALUATED.code(), 0L));
            verifyCounts.add(statusCounts.getOrDefault(OrderStatus.VERIFY.code(), 0L));
            timeoutCounts.add(statusCounts.getOrDefault(OrderStatus.TIMEOUT.code(), 0L));

            totals.add(statusCounts.values().stream().reduce(0L, Long::sum));
        }

        vo.setXDates(xdates);
        vo.setTotals(totals);
        vo.setWaitCounts(waitCounts);
        vo.setPayedCounts(payedCounts);
        vo.setShippedCounts(shippedCounts);
        vo.setReceivedCounts(receivedCounts);
        vo.setCancelCounts(cancelCounts);
        vo.setBeingRefundCounts(beingRefundCounts);
        vo.setRefundedCounts(refundedCounts);
        vo.setRefuseRefundCounts(refuseRefundCounts);
        vo.setGroupingCounts(groupingCounts);
        vo.setEvaluatedCounts(evaluatedCounts);
        vo.setVerifyCounts(verifyCounts);
        vo.setTimeoutCounts(timeoutCounts);
        return vo;
    }

    @Override
    public ExamineStatisticsVO examineStatistics() {

        // 动态
        long talkNum = iTravelTalkService.count(new LambdaQueryWrapper<TravelTalk>()
                .eq(TravelTalk::getStatus, 1)
        );

        // 企业
        long firmNum = iTravelFirmService.count(new LambdaQueryWrapper<TravelFirm>()
                .eq(TravelFirm::getStatus, 3)
        );

        ExamineStatisticsVO vo = new ExamineStatisticsVO();
        vo.setTalkNum(talkNum);
        vo.setFirmNum(firmNum);
        return vo;
    }

    @Override
    public TalkStatisticsVO talkStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange(statisticsBo.getFindDate(), statisticsBo.getFindType());

        long waitExamineCount = iTravelTalkService.count(new LambdaQueryWrapper<TravelTalk>()
                .between(TravelTalk::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime())
                .eq(TravelTalk::getStatus, 1)
        );

        long examinePassCount = iTravelTalkService.count(new LambdaQueryWrapper<TravelTalk>()
                .between(TravelTalk::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime())
                .eq(TravelTalk::getStatus, 2)
        );

        long examineFailCount = iTravelTalkService.count(new LambdaQueryWrapper<TravelTalk>()
                .between(TravelTalk::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime())
                .eq(TravelTalk::getStatus, 3)
        );

        long totalCount = iTravelTalkService.count(new LambdaQueryWrapper<TravelTalk>()
                .between(TravelTalk::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime())
        );

        TalkStatisticsVO vo = new TalkStatisticsVO();
        vo.setWaitExamineCount(waitExamineCount);
        vo.setExaminePassCount(examinePassCount);
        vo.setTotalCount(totalCount);
        vo.setExamineFailCount(examineFailCount);

        return vo;
    }

    private List<SelfOrder> listOrder(LocalDateTime startTime, LocalDateTime endTime) {
        LambdaQueryWrapper<SelfOrder> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(SelfOrder::getCreateTime, startTime, endTime);

        return iSelfOrderService.list(queryWrapper);
    }

    private Long countBaseInfo(LocalDateTime startTime, LocalDateTime endTime, Integer cityType) {
        LambdaQueryWrapper<TravelBaseInfo> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(Objects.nonNull(cityType), TravelBaseInfo::getCityType, cityType)
                .between(TravelBaseInfo::getCreateTime, startTime, endTime);

        return iTravelBaseInfoService.count(queryWrapper);
    }

    private Long getUserCount(LocalDateTime startTime, LocalDateTime endTime) {
        LambdaQueryWrapper<UserEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(UserEntity::getCreateTime, startTime, endTime);

        return iUserService.count(queryWrapper);
    }

    private BigDecimal getYearAmount() {
        StartAndEndTime startAndEndTime = DateUtil.year();
        List<Integer> statusList = Arrays.asList(OrderStatus.CANCEL.code(), OrderStatus.REFUNDED.code(), OrderStatus.WAIT.code());

        return iSelfOrderService.sum(statusList, startAndEndTime.getStartTime(), startAndEndTime.getEndTime());
    }

    private BigDecimal getMonthAmount() {
        StartAndEndTime startAndEndTime = DateUtil.month();
        List<Integer> statusList = Arrays.asList(OrderStatus.CANCEL.code(), OrderStatus.REFUNDED.code(), OrderStatus.WAIT.code());

        return iSelfOrderService.sum(statusList, startAndEndTime.getStartTime(), startAndEndTime.getEndTime());
    }

    private BigDecimal getDayAmount() {
        StartAndEndTime startAndEndTime = DateUtil.today();
        List<Integer> statusList = Arrays.asList(OrderStatus.CANCEL.code(), OrderStatus.REFUNDED.code(), OrderStatus.WAIT.code());

        return iSelfOrderService.sum(statusList, startAndEndTime.getStartTime(), startAndEndTime.getEndTime());
    }

    private Long getDayOrderCount() {
        StartAndEndTime startAndEndTime = DateUtil.today();

        LambdaQueryWrapper<SelfOrder> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(SelfOrder::getCreateTime, startAndEndTime.getStartTime(), startAndEndTime.getEndTime());

        return iSelfOrderService.count(queryWrapper);
    }


    private Long getYearUserCount() {
        StartAndEndTime startAndEndTime = DateUtil.year();

        LambdaQueryWrapper<UserEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(UserEntity::getCreateTime, startAndEndTime.getStartTime(), startAndEndTime.getEndTime());

        return iUserService.count(queryWrapper);
    }

    private Long getMonthUserCount() {
        StartAndEndTime startAndEndTime = DateUtil.month();

        LambdaQueryWrapper<UserEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(UserEntity::getCreateTime, startAndEndTime.getStartTime(), startAndEndTime.getEndTime());

        return iUserService.count(queryWrapper);
    }

    private Long getTodayUserCount() {
        StartAndEndTime startAndEndTime = DateUtil.today();

        LambdaQueryWrapper<UserEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(UserEntity::getCreateTime, startAndEndTime.getStartTime(), startAndEndTime.getEndTime());

        return iUserService.count(queryWrapper);
    }

    private Long getTotalUserCount() {
        return iUserService.count();
    }

}
