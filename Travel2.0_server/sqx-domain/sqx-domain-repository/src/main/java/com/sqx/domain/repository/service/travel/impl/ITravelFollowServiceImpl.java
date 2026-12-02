package com.sqx.domain.repository.service.travel.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.entity.travel.TravelFollow;
import com.sqx.domain.repository.entity.travel.TravelTalk;
import com.sqx.domain.repository.service.travel.ITravelFollowService;
import com.sqx.domain.repository.mapper.travel.TravelFollowMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
* @author Administrator
* @description 针对表【travel_follow】的数据库操作Service实现
* @createDate 2024-08-08 10:22:53
*/
@Service
public class ITravelFollowServiceImpl extends ServiceImpl<TravelFollowMapper, TravelFollow>
    implements ITravelFollowService {

    @Resource
    private TravelFollowMapper travelFollowMapper;

    @Override
    public IPage<TravelTalk> followPage(Page<TravelTalk> initPage, Long userId) {
        return travelFollowMapper.followPage(initPage, userId);
    }
}




