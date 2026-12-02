package com.sqx.domain.repository.service.travel;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.domain.repository.domain.travel.TalkLikePageBo;
import com.sqx.domain.repository.entity.travel.GoodTalk;
import com.sqx.domain.repository.entity.travel.TravelTalk;

/**
* @author Administrator
* @description 针对表【good_talk】的数据库操作Service
* @createDate 2024-08-07 15:27:14
*/
public interface IGoodTalkService extends IService<GoodTalk> {

    IPage<TravelTalk> likePage(Page<TravelTalk> initPage, TalkLikePageBo talkLikePageBo);
}
