package com.sqx.domain.repository.service.travel.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.domain.travel.TalkLikePageBo;
import com.sqx.domain.repository.entity.travel.GoodTalk;
import com.sqx.domain.repository.entity.travel.TravelTalk;
import com.sqx.domain.repository.service.travel.IGoodTalkService;
import com.sqx.domain.repository.mapper.travel.GoodTalkMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
* @author Administrator
* @description 针对表【good_talk】的数据库操作Service实现
* @createDate 2024-08-07 15:27:14
*/
@Service
public class IGoodTalkServiceImpl extends ServiceImpl<GoodTalkMapper, GoodTalk>
    implements IGoodTalkService {

    @Resource
    private GoodTalkMapper goodTalkMapper;

    @Override
    public IPage<TravelTalk> likePage(Page<TravelTalk> initPage, TalkLikePageBo talkLikePageBo) {
        return goodTalkMapper.likePage(initPage, talkLikePageBo);
    }
}




