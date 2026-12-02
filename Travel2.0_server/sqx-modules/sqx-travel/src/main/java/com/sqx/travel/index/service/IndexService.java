package com.sqx.travel.index.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.domain.repository.domain.travel.RechargeRecordBo;
import com.sqx.domain.repository.domain.travel.RechargeRecordVo;
import com.sqx.travel.index.domain.bo.LineStatisticsBO;
import com.sqx.travel.index.domain.bo.StatisticsBo;
import com.sqx.travel.index.domain.vo.*;

/**
 * @author chengming
 * @since 2025/9/30
 */
public interface IndexService {

//    MyDataVo myData(Long userId);

    RechargeStatisticsVo rechargeStatistics(StatisticsBo statisticsBo);

    IPage<RechargeRecordVo> rechargeRecord(RechargeRecordBo rechargeRecordBo);

    IndexStatisticsVo indexStatistics();

    UserStatisticsVo userStatistics(StatisticsBo statisticsBo);

    OrderStatisticsVo orderStatistics(StatisticsBo statisticsBo);

    CashoutStatisticsVo cashOutStatistics(StatisticsBo statisticsBo);

    ProductStatisticsVo productStatistics(StatisticsBo statisticsBo);

    UserLineVO userLine(LineStatisticsBO lineStatisticsBO);

    OrderLineVO orderLine(LineStatisticsBO lineStatisticsBO);

    ExamineStatisticsVO examineStatistics();

    TalkStatisticsVO talkStatistics(StatisticsBo statisticsBo);

}
