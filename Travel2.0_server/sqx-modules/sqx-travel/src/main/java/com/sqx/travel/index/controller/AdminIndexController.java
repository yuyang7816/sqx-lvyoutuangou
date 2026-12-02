package com.sqx.travel.index.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.RechargeRecordBo;
import com.sqx.domain.repository.domain.travel.RechargeRecordVo;
import com.sqx.travel.index.domain.bo.LineStatisticsBO;
import com.sqx.travel.index.domain.bo.StatisticsBo;
import com.sqx.travel.index.domain.vo.*;
import com.sqx.travel.index.service.IndexService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2025/9/30
 */
@Api(value = "管理端-首页统计", tags = "管理端-首页统计")
@RestController
@RequestMapping("admin/index")
public class AdminIndexController {

    @Resource
    private IndexService indexService;

    @ApiOperation("充值统计")
    @PostMapping("rechargeStatistics")
    public Result<RechargeStatisticsVo> rechargeStatistics(@RequestBody StatisticsBo statisticsBo) {
        RechargeStatisticsVo vo = indexService.rechargeStatistics(statisticsBo);
        return Result.success(vo);
    }

    @ApiOperation("充值记录")
    @PostMapping("rechargeRecord")
    public Result<IPage<RechargeRecordVo>> rechargeRecord(@RequestBody RechargeRecordBo rechargeRecordBo) {
        IPage<RechargeRecordVo> voIPage = indexService.rechargeRecord(rechargeRecordBo);
        return Result.success(voIPage);
    }

    @ApiOperation("首页统计")
    @GetMapping("indexStatistics")
    public Result<IndexStatisticsVo> indexStatistics() {
        IndexStatisticsVo vo = indexService.indexStatistics();
        return Result.success(vo);
    }

    @ApiOperation("用户分析")
    @PostMapping("userStatistics")
    public Result<UserStatisticsVo> userStatistics(@RequestBody StatisticsBo statisticsBo) {
        UserStatisticsVo vo = indexService.userStatistics(statisticsBo);
        return Result.success(vo);
    }

    @ApiOperation("订单统计")
    @PostMapping("orderStatistics")
    public Result<OrderStatisticsVo> orderStatistics(@RequestBody StatisticsBo statisticsBo) {
        OrderStatisticsVo vo = indexService.orderStatistics(statisticsBo);
        return Result.success(vo);
    }

    @ApiOperation("提现统计")
    @PostMapping("cashOutStatistics")
    public Result<CashoutStatisticsVo> cashOutStatistics(@RequestBody StatisticsBo statisticsBo) {
        CashoutStatisticsVo vo = indexService.cashOutStatistics(statisticsBo);
        return Result.success(vo);
    }

    @ApiOperation("旅游商品统计")
    @PostMapping("productStatistics")
    public Result<ProductStatisticsVo> productStatistics(@RequestBody StatisticsBo statisticsBo) {
        ProductStatisticsVo vo = indexService.productStatistics(statisticsBo);
        return Result.success(vo);
    }

    @Operation(summary = "订单折线图")
    @PostMapping("orderLine")
    public Result<OrderLineVO> orderLine(@RequestBody LineStatisticsBO lineStatisticsBO) {
        OrderLineVO vo = indexService.orderLine(lineStatisticsBO);
        return Result.success(vo);
    }

    @Operation(summary = "用户增长折线图")
    @PostMapping("userLine")
    public Result<UserLineVO> userLine(@RequestBody LineStatisticsBO lineStatisticsBO) {
        UserLineVO vo = indexService.userLine(lineStatisticsBO);
        return Result.success(vo);
    }

    @Operation(summary = "待审核统计")
    @PostMapping("examineStatistics")
    public Result<ExamineStatisticsVO> examineStatistics() {
        ExamineStatisticsVO vo = indexService.examineStatistics();
        return Result.success(vo);
    }

    @Operation(summary = "动态统计")
    @PostMapping("talkStatistics")
    public Result<TalkStatisticsVO> talkStatistics(@RequestBody StatisticsBo statisticsBo) {
        TalkStatisticsVO vo = indexService.talkStatistics(statisticsBo);
        return Result.success(vo);
    }
}
