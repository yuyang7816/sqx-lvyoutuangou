package com.sqx.travel.follow.service;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.follow.domain.bo.FollowSaveBo;

/**
 * @author chengming
 * @since 2024/8/8
 */
public interface FollowService {
    Result save(FollowSaveBo followSaveBo);

    Result followList(Long userId, Integer page, Integer limit);

    Result fansList(Long userId, Integer page, Integer limit);
}
