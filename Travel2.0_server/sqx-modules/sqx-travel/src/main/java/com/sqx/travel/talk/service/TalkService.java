package com.sqx.travel.talk.service;

import com.sqx.common.core.domain.Result;
import com.sqx.domain.repository.domain.travel.TalkLikePageBo;
import com.sqx.domain.repository.domain.travel.TalkListBo;
import com.sqx.domain.repository.domain.travel.TalkPageBo;
import com.sqx.travel.talk.domain.bo.*;

/**
 * @author chengming
 * @since 2024/8/7
 */
public interface TalkService {
    Result save(TalkSaveBo talkSaveBo);

    Result update(TalkUpdateBo talkUpdateBo);

    Result updateStatus(Long talkId, Integer status);

    Result delete(Long talkId);

    Result page(Integer page, Integer limit, TalkPageBo talkPageBo);

    Result info(Long userId, Long talkId);

    Result pageAdmin(Integer page, Integer limit, TalkListBo talkListBo);

    Result examine(TalkExamineBo talkExamineBo);

    Result likePage(Integer page, Integer limit, TalkLikePageBo talkLikePageBo);

    Result followPage(Integer page, Integer limit, TalkFollowPageBo talkFollowPageBo);

}
