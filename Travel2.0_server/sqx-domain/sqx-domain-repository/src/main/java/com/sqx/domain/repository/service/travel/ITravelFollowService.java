package com.sqx.domain.repository.service.travel;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.domain.repository.entity.travel.TravelFollow;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.domain.repository.entity.travel.TravelTalk;

/**
* @author Administrator
* @description 针对表【travel_follow】的数据库操作Service
* @createDate 2024-08-08 10:22:54
*/
public interface ITravelFollowService extends IService<TravelFollow> {

    IPage<TravelTalk> followPage(Page<TravelTalk> initPage, Long userId);
}
