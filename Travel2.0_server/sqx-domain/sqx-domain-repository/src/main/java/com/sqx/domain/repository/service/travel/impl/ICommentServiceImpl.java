package com.sqx.domain.repository.service.travel.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.entity.travel.Comment;
import com.sqx.domain.repository.mapper.travel.CommentMapper;
import com.sqx.domain.repository.service.travel.ICommentService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Administrator
* @description 针对表【comment】的数据库操作Service实现
* @createDate 2024-08-07 13:25:11
*/
@Service
public class ICommentServiceImpl extends ServiceImpl<CommentMapper, Comment>
    implements ICommentService {

    @Override
    public List<Comment> listByFirmUserId(Long userId) {
        return this.baseMapper.listByFirmUserId(userId);
    }
}




