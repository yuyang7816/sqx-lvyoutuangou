package com.sqx.domain.repository.service.travel;

import com.sqx.domain.repository.entity.travel.GoodComment;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Administrator
* @description 针对表【good_comment】的数据库操作Service
* @createDate 2024-08-07 15:45:18
*/
public interface IGoodCommentService extends IService<GoodComment> {

    Boolean checkGood(Long userId, Long commentId);
}
