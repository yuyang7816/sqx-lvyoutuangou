package com.sqx.domain.repository.mapper.travel;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.domain.repository.domain.travel.TalkListBo;
import com.sqx.domain.repository.domain.travel.TalkPageBo;
import com.sqx.domain.repository.domain.travel.TravelTalkInfoVo;
import com.sqx.domain.repository.entity.travel.TravelTalk;
import org.apache.ibatis.annotations.Param;

/**
* @author Administrator
* @description 针对表【travel_talk(动态表)】的数据库操作Mapper
* @createDate 2024-08-07 10:02:12
* @Entity com.sqx.domain.repository.domain.TravelTalk
*/
public interface TravelTalkMapper extends BaseMapper<TravelTalk> {

    IPage<TravelTalkInfoVo> pageAdmin(Page<TravelTalk> initPage, @Param("param") TalkListBo talkListBo);

    void incrPopularValue(@Param("talkId") Long talkId, @Param("num") Integer num);

    IPage<TravelTalk> pageInfo(Page<TravelTalk> initPage, @Param("param") TalkPageBo talkPageBo);
}




