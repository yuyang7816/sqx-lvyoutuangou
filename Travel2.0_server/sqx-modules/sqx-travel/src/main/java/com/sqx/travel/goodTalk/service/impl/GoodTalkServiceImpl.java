package com.sqx.travel.goodTalk.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.entity.travel.GoodTalk;
import com.sqx.domain.repository.service.travel.IGoodTalkService;
import com.sqx.travel.goodTalk.domain.GoodTalkSaveBo;
import com.sqx.travel.goodTalk.service.GoodTalkService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Service
public class GoodTalkServiceImpl implements GoodTalkService {
    @Resource
    private IGoodTalkService goodTalkService;

    @Override
    public Result save(GoodTalkSaveBo goodTalkSaveBo) {
        GoodTalk goodTalk = getGoodTalkByTalkIdAndUserId(goodTalkSaveBo.getTalkId(), goodTalkSaveBo.getUserId());
        if (Objects.isNull(goodTalk)) {
            GoodTalk goodTalkSaveEntity = new GoodTalk();
            BeanUtils.copyProperties(goodTalkSaveBo, goodTalkSaveEntity);
            goodTalkService.save(goodTalkSaveEntity);
        } else {
            goodTalkService.removeById(goodTalk);
        }

        return Result.success();
    }

    private GoodTalk getGoodTalkByTalkIdAndUserId(Long talkId, Long userId) {
        QueryWrapper<GoodTalk> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(GoodTalk::getTalkId, talkId)
                .eq(GoodTalk::getUserId, userId);

        return goodTalkService.getOne(queryWrapper);
    }
}
