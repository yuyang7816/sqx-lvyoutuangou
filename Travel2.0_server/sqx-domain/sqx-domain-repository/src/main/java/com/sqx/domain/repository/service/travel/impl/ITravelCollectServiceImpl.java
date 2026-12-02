package com.sqx.domain.repository.service.travel.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.entity.travel.TravelCollect;
import com.sqx.domain.repository.service.travel.ITravelCollectService;
import com.sqx.domain.repository.mapper.travel.TravelCollectMapper;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【travel_collect(我的收藏
)】的数据库操作Service实现
* @createDate 2024-08-09 16:38:57
*/
@Service
public class ITravelCollectServiceImpl extends ServiceImpl<TravelCollectMapper, TravelCollect>
    implements ITravelCollectService {

    @Override
    public Boolean checkUserCollect(Long userId, Long targetId, Integer collectType) {
        QueryWrapper<TravelCollect> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(TravelCollect::getUserId, userId)
                .eq(TravelCollect::getTargetId, targetId)
                .eq(TravelCollect::getCollectType, collectType);

        return this.exists(queryWrapper);
    }
}




