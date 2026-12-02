package com.sqx.travel.tour.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.entity.travel.TravelBaseInfo;
import com.sqx.domain.repository.entity.travel.TravelJourney;
import com.sqx.domain.repository.entity.travel.TravelTimePeriod;
import com.sqx.domain.repository.service.travel.ITravelBaseInfoService;
import com.sqx.domain.repository.service.travel.ITravelJourneyService;
import com.sqx.domain.repository.service.travel.ITravelTimePeriodService;
import com.sqx.travel.tour.domain.TimePeriodDto;
import com.sqx.travel.tour.domain.bo.TravelTimePeriodPageBo;
import com.sqx.travel.tour.domain.bo.TravelTimePeriodSaveBo;
import com.sqx.travel.tour.domain.bo.TravelTimePeriodUpdateBo;
import com.sqx.travel.tour.service.TravelTimePeriodService;
import com.sqx.travel.tour.utils.TravelDateUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2024/8/6
 */
@Service
public class TravelTimePeriodServiceImpl implements TravelTimePeriodService {
    @Resource
    private ITravelTimePeriodService travelTimePeriodService;
    @Resource
    private ITravelJourneyService travelJourneyService;
    @Resource
    private ITravelBaseInfoService travelBaseInfoService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result save(TravelTimePeriodSaveBo travelTimePeriodSaveBo) {
//        checkRepeatTimePeriod(travelTimePeriodSaveBo, travelTimePeriodSaveBo.getBaseInfoId());
        // 校验旅游时间段
        checkTimePeriod(travelTimePeriodSaveBo.getStartTime(), travelTimePeriodSaveBo.getEndTime());

        // 旅游基本信息
        TravelBaseInfo travelBaseInfo = travelBaseInfoService.getById(travelTimePeriodSaveBo.getBaseInfoId());
        if (Objects.isNull(travelBaseInfo)) {
            throw new SqxException("旅游信息不存在");
        }

        TravelTimePeriod travelTimePeriod = new TravelTimePeriod();
        BeanUtils.copyProperties(travelTimePeriodSaveBo, travelTimePeriod);
        travelTimePeriodService.save(travelTimePeriod);

        // 保存旅游行程
        if (CollectionUtils.isNotEmpty(travelTimePeriodSaveBo.getTravelJourneyList())) {
            travelJourneyService.remove(new LambdaQueryWrapper<TravelJourney>()
                    .eq(TravelJourney::getBaseInfoId, travelTimePeriod.getBaseInfoId())
                    .eq(TravelJourney::getTimePeriodId, travelTimePeriod.getId())
            );

            List<TravelJourney> travelJourneyList = travelTimePeriodSaveBo.getTravelJourneyList();
            for (TravelJourney travelJourney : travelJourneyList) {
                travelJourney.setBaseInfoId(travelTimePeriod.getBaseInfoId());
                travelJourney.setTimePeriodId(travelTimePeriod.getId());
            }

            travelJourneyService.saveBatch(travelJourneyList);
        }

        return Result.success(travelTimePeriod);
    }

    /**
     * 校验旅游时间段
     * @param startTime 开始时间
     * @param endTime 结束时间
     */
    private void checkTimePeriod(LocalDateTime startTime, LocalDateTime endTime) {
        // 旅游结束时间不能早于开始时间
        if (TravelDateUtil.checkEndTimeEarlierThanStartTime(startTime, endTime)) {
            throw new SqxException("旅游结束时间不能早于开始时间");
        }

        // 旅游开始时间不能早于当前时间
        if (TravelDateUtil.checkTimeEarlierThanNow(startTime)) {
            throw new SqxException("旅游开始时间不能早于当前时间");
        }
    }

    /**
     * 校验旅游时间段是否重复
     * @param travelTimePeriodSaveBo 时间段列表
     * @param baseInfoId 旅游信息id
     */
    private void checkRepeatTimePeriod(TravelTimePeriodSaveBo travelTimePeriodSaveBo, Long baseInfoId) {
        List<TimePeriodDto> timePeriodDtoList = new ArrayList<>();
        TimePeriodDto currTimePeriodDto = new TimePeriodDto();
        currTimePeriodDto.setStartTime(travelTimePeriodSaveBo.getStartTime());
        currTimePeriodDto.setEndTime(travelTimePeriodSaveBo.getEndTime());
        timePeriodDtoList.add(currTimePeriodDto);

        // 查询已经有的时间段
        if (Objects.nonNull(baseInfoId)) {
            QueryWrapper<TravelTimePeriod> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(TravelTimePeriod::getBaseInfoId, baseInfoId);
            List<TravelTimePeriod> timePeriodList = travelTimePeriodService.list(queryWrapper);

            List<TimePeriodDto> alreadyTimePeriodList = timePeriodList.stream().map(item -> {
                TimePeriodDto timePeriodDto = new TimePeriodDto();
                timePeriodDto.setStartTime(item.getStartTime());
                timePeriodDto.setEndTime(item.getEndTime());

                return timePeriodDto;
            }).collect(Collectors.toList());

            timePeriodDtoList.addAll(alreadyTimePeriodList);
        }

        if (checkForOverlap(timePeriodDtoList)) {
            throw new SqxException("旅游时间段有重叠，请检查后再提交");
        }
    }

    /**
     * 校验时间段是否有重叠
     * @param timePeriodDtoList
     * @return
     */
    private boolean checkForOverlap(List<TimePeriodDto> timePeriodDtoList) {
        // 按开始时间排序
        timePeriodDtoList.sort(Comparator.comparing(TimePeriodDto::getStartTime));

        TimePeriodDto prev = null;
        for (TimePeriodDto current : timePeriodDtoList) {
            if (prev != null && prev.getEndTime().isAfter(current.getStartTime())) {
                // 发现重叠
                return true;
            }

            prev = current;
        }

        // 没有重叠
        return false;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result update(TravelTimePeriodUpdateBo travelTimePeriodUpdateBo) {
        TravelTimePeriod travelTimePeriod = travelTimePeriodService.getById(travelTimePeriodUpdateBo.getId());
        if (Objects.isNull(travelTimePeriod)) {
            throw new SqxException("旅游时间段不存在");
        }
        BeanUtils.copyProperties(travelTimePeriodUpdateBo, travelTimePeriod);
        travelTimePeriodService.updateById(travelTimePeriod);

        // 修改旅游行程
        if (CollectionUtils.isNotEmpty(travelTimePeriodUpdateBo.getTravelJourneyList())) {
            List<TravelJourney> travelJourneyList = travelTimePeriodUpdateBo.getTravelJourneyList();
            travelJourneyService.saveOrUpdateBatch(travelJourneyList);
        }

        return Result.success();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result delete(Long id) {
        TravelTimePeriod travelTimePeriod = travelTimePeriodService.getById(id);
        if (Objects.isNull(travelTimePeriod)) {
            throw new SqxException("旅游时间段不存在");
        }

        travelTimePeriodService.removeById(id);

        // 删除旅游行程
        TravelTimePeriodServiceImpl currentProxy = (TravelTimePeriodServiceImpl) AopContext.currentProxy();
        currentProxy.removeJourney(id);
        return Result.success();
    }

    @Override
    public Result page(TravelTimePeriodPageBo travelTimePeriodPageBo) {
        Page<TravelTimePeriod> initPage = PageUtil.initPage(travelTimePeriodPageBo.getPage(), travelTimePeriodPageBo.getLimit());

        LambdaQueryWrapper<TravelTimePeriod> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(TravelTimePeriod::getBaseInfoId, travelTimePeriodPageBo.getBaseInfoId());

        Page<TravelTimePeriod> travelTimePeriodPage = travelTimePeriodService.page(initPage, queryWrapper);
        return Result.success(travelTimePeriodPage);
    }

    /**
     * 删除旅游行程
     * @param timePeriodId
     */
    @Transactional(rollbackFor = Exception.class)
    public void removeJourney(Long timePeriodId) {
        QueryWrapper<TravelJourney> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TravelJourney::getTimePeriodId, timePeriodId);

        travelJourneyService.remove(queryWrapper);
    }
}
