package com.sqx.domain.repository.mapper.travel;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.domain.repository.entity.travel.TravelFollow;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.domain.repository.entity.travel.TravelTalk;
import org.apache.ibatis.annotations.Param;

/**
* @author Administrator
* @description 针对表【travel_follow】的数据库操作Mapper
* @createDate 2024-08-08 10:22:54
* @Entity com.sqx.domain.repository.entity.travel.TravelFollow
*/
public interface TravelFollowMapper extends BaseMapper<TravelFollow> {

    IPage<TravelTalk> followPage(Page<TravelTalk> initPage, @Param("userId") Long userId);
}




