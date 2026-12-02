package com.sqx.travel.tour.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.entity.travel.TravelJourney;
import com.sqx.domain.repository.service.travel.ITravelJourneyService;
import com.sqx.travel.tour.domain.bo.TravelJourneyPageBo;
import com.sqx.travel.tour.domain.bo.TravelJourneySaveBo;
import com.sqx.travel.tour.domain.bo.TravelJourneyUpdateBo;
import com.sqx.travel.tour.service.TravelJourneyService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/8/6
 */
@Service
public class TravelJourneyServiceImpl implements TravelJourneyService {
    @Resource
    private ITravelJourneyService travelJourneyService;

    @Override
    public Result save(TravelJourneySaveBo travelJourneySaveBo) {
        TravelJourney travelJourney = new TravelJourney();
        BeanUtils.copyProperties(travelJourneySaveBo, travelJourney);

        travelJourneyService.save(travelJourney);
        return Result.success();
    }

    @Override
    public Result update(TravelJourneyUpdateBo travelJourneyUpdateBo) {
        TravelJourney travelJourney = travelJourneyService.getById(travelJourneyUpdateBo.getId());
        if (Objects.isNull(travelJourney)) {
            throw new SqxException("旅游行程不存在");
        }

        BeanUtils.copyProperties(travelJourneyUpdateBo, travelJourney);
        travelJourneyService.updateById(travelJourney);
        return Result.success();
    }

    @Override
    public Result info(Long id) {
        TravelJourney travelJourney = travelJourneyService.getById(id);
        if (Objects.isNull(travelJourney)) {
            throw new SqxException("旅游行程不存在");
        }

        return Result.success(travelJourney);
    }

    @Override
    public Result getInfoByTimePeriodId(Long timePeriodId) {
        QueryWrapper<TravelJourney> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TravelJourney::getTimePeriodId, timePeriodId);

        List<TravelJourney> travelJourneyList = travelJourneyService.list(queryWrapper);
        return Result.success(travelJourneyList);
    }

    @Override
    public Result delete(Long id) {
        TravelJourney travelJourney = travelJourneyService.getById(id);
        if (Objects.isNull(travelJourney)) {
            throw new SqxException("旅游行程不存在");
        }

        travelJourneyService.removeById(id);
        return Result.success();
    }

    @Override
    public Result deleteInfoByTimePeriodId(Long timePeriodId) {
        QueryWrapper<TravelJourney> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TravelJourney::getTimePeriodId, timePeriodId);

        travelJourneyService.remove(queryWrapper);
        return Result.success();
    }

    @Override
    public Result page(TravelJourneyPageBo travelJourneyPageBo) {
        Page<TravelJourney> initPage = PageUtil.initPage(travelJourneyPageBo.getPage(), travelJourneyPageBo.getLimit());

        LambdaQueryWrapper<TravelJourney> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TravelJourney::getTimePeriodId, travelJourneyPageBo.getTimePeriodId());

        Page<TravelJourney> travelJourneyPage = travelJourneyService.page(initPage, queryWrapper);
        return Result.success(travelJourneyPage);
    }
}
