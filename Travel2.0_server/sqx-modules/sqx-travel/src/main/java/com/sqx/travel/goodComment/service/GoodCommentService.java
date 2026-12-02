package com.sqx.travel.goodComment.service;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.goodComment.domain.GoodCommentSaveBo;

/**
 * @author chengming
 * @since 2024/8/7
 */
public interface GoodCommentService {
    Result save(GoodCommentSaveBo goodCommentSaveBo);
}
