package com.sqx.travel.goodTalk.service;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.goodTalk.domain.GoodTalkSaveBo;

/**
 * @author chengming
 * @since 2024/8/7
 */
public interface GoodTalkService {
    Result save(GoodTalkSaveBo goodTalkSaveBo);
}
