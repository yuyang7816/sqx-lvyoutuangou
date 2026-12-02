package com.sqx.domain.repository.service.travel.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.domain.travel.TalkPageBo;
import com.sqx.domain.repository.entity.travel.TravelTalk;
import com.sqx.domain.repository.mapper.travel.TravelTalkMapper;
import com.sqx.domain.repository.service.travel.ITravelTalkService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
* @author Administrator
* @description 针对表【travel_talk(动态表)】的数据库操作Service实现
* @createDate 2024-08-07 10:02:12
*/
@Service
public class ITravelTalkServiceImpl extends ServiceImpl<TravelTalkMapper, TravelTalk>
    implements ITravelTalkService {

    @Resource
    private TravelTalkMapper travelTalkMapper;

    @Override
    public void incrPopularValue(Long talkId, int num) {
        travelTalkMapper.incrPopularValue(talkId, num);
    }

    @Override
    public IPage<TravelTalk> pageInfo(Page<TravelTalk> initPage, TalkPageBo talkPageBo) {
        return this.baseMapper.pageInfo(initPage, talkPageBo);
    }
}




