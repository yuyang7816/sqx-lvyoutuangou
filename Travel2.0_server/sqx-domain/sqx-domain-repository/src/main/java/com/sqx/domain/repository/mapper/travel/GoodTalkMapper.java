package com.sqx.domain.repository.mapper.travel;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.domain.repository.domain.travel.TalkLikePageBo;
import com.sqx.domain.repository.entity.travel.GoodTalk;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.domain.repository.entity.travel.TravelTalk;
import org.apache.ibatis.annotations.Param;

/**
* @author Administrator
* @description 针对表【good_talk】的数据库操作Mapper
* @createDate 2024-08-07 15:27:14
* @Entity com.sqx.domain.repository.entity.travel.GoodTalk
*/
public interface GoodTalkMapper extends BaseMapper<GoodTalk> {

    IPage<TravelTalk> likePage(Page<TravelTalk> initPage, @Param("param") TalkLikePageBo talkLikePageBo);
}




