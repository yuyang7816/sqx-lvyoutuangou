package com.sqx.travel.collect.service;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.collect.domain.bo.CollectSaveBo;

/**
 * @author chengming
 * @since 2024/8/9
 */
public interface CollectService {
    Result save(CollectSaveBo collectSaveBo);

    Result list(Integer page, Integer limit, Long userId, Integer collectType);
}
