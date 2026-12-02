package com.sqx.domain.repository.service.travel.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.entity.travel.GoodComment;
import com.sqx.domain.repository.mapper.travel.GoodCommentMapper;
import com.sqx.domain.repository.service.travel.IGoodCommentService;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【good_comment】的数据库操作Service实现
* @createDate 2024-08-07 15:45:18
*/
@Service
public class IGoodCommentServiceImpl extends ServiceImpl<GoodCommentMapper, GoodComment>
    implements IGoodCommentService {

    @Override
    public Boolean checkGood(Long userId, Long commentId) {
        QueryWrapper<GoodComment> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(GoodComment::getUserId, userId)
                .eq(GoodComment::getCommentId, commentId);

        return this.exists(queryWrapper);
    }
}




