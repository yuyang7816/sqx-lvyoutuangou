package com.sqx.travel.collect.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.entity.travel.TravelApplyInfo;
import com.sqx.domain.repository.entity.travel.TravelBaseInfo;
import com.sqx.domain.repository.entity.travel.TravelCollect;
import com.sqx.domain.repository.service.travel.ITravelApplyInfoService;
import com.sqx.domain.repository.service.travel.ITravelBaseInfoService;
import com.sqx.domain.repository.service.travel.ITravelCollectService;
import com.sqx.travel.collect.domain.bo.CollectSaveBo;
import com.sqx.travel.collect.domain.vo.TravelCollectVo;
import com.sqx.travel.collect.service.CollectService;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2024/8/9
 */
@Service
public class CollectServiceImpl implements CollectService {
    @Resource
    private ITravelCollectService travelCollectService;
    @Resource
    private ITravelBaseInfoService travelBaseInfoService;
    @Resource
    private ITravelApplyInfoService iTravelApplyInfoService;

    @Override
    public Result save(CollectSaveBo collectSaveBo) {
        QueryWrapper<TravelCollect> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelCollect::getUserId, collectSaveBo.getUserId())
                .eq(TravelCollect::getTargetId, collectSaveBo.getTargetId())
                .eq(TravelCollect::getCollectType, collectSaveBo.getCollectType());
        boolean exists = travelCollectService.exists(queryWrapper);

        if (exists) {
            travelCollectService.remove(queryWrapper);
        } else {
            TravelCollect travelCollect = new TravelCollect();
            BeanUtils.copyProperties(collectSaveBo, travelCollect);

            travelCollectService.save(travelCollect);
        }
        return Result.success();
    }

    @Override
    public Result list(Integer page, Integer limit, Long userId, Integer collectType) {
        Page<TravelCollect> initPage = PageUtil.initPage(page, limit);
        List<TravelCollectVo> voList = new ArrayList<>();

        QueryWrapper<TravelCollect> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelCollect::getUserId, userId)
                .eq(TravelCollect::getCollectType, collectType)
                .orderByDesc(TravelCollect::getCreateTime);

        Page<TravelCollect> collectPage = travelCollectService.page(initPage, queryWrapper);
        if (CollectionUtils.isNotEmpty(collectPage.getRecords())) {
            List<Long> targetIdList = collectPage.getRecords().stream().map(TravelCollect::getTargetId).collect(Collectors.toList());

            // 团游
            if (1 == collectType) {
                List<TravelBaseInfo> baseInfoList = travelBaseInfoService.list(new QueryWrapper<TravelBaseInfo>()
                        .lambda()
                        .in(TravelBaseInfo::getId, targetIdList)
                );

                Map<Long, TravelBaseInfo> baseInfoMap = baseInfoList.stream().collect(HashMap::new, (map, item) -> map.put(item.getId(), item), HashMap::putAll);
                for (TravelCollect travelCollect : collectPage.getRecords()) {
                    if (baseInfoMap.containsKey(travelCollect.getTargetId())) {
                        TravelCollectVo vo = new TravelCollectVo();
                        vo.setTravelCollect(travelCollect);
                        vo.setTravelBaseInfo(baseInfoMap.get(travelCollect.getTargetId()));

                        long count = iTravelApplyInfoService.count(new LambdaQueryWrapper<TravelApplyInfo>().eq(TravelApplyInfo::getBaseInfoId, travelCollect.getTargetId()));
                        vo.setApplyCount(count);
                        voList.add(vo);
                    }
                }
            }

            // 其他的
        }

        IPage<TravelCollectVo> voIPage = PageUtil.copyPage(collectPage, voList);
        return Result.success(voIPage);
    }
}
