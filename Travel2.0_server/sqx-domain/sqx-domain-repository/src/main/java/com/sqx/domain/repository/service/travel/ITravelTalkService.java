package com.sqx.domain.repository.service.travel;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.domain.repository.domain.travel.TalkPageBo;
import com.sqx.domain.repository.entity.travel.TravelTalk;

/**
* @author Administrator
* @description 针对表【travel_talk(动态表)】的数据库操作Service
* @createDate 2024-08-07 10:02:12
*/
public interface ITravelTalkService extends IService<TravelTalk> {

    void incrPopularValue(Long talkId, int num);

    IPage<TravelTalk> pageInfo(Page<TravelTalk> initPage, TalkPageBo talkPageBo);
}
