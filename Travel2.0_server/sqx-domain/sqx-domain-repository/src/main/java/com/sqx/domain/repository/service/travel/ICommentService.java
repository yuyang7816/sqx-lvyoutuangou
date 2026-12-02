package com.sqx.domain.repository.service.travel;

import com.sqx.domain.repository.entity.travel.Comment;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author Administrator
* @description 针对表【comment】的数据库操作Service
* @createDate 2024-08-07 13:25:11
*/
public interface ICommentService extends IService<Comment> {

    List<Comment> listByFirmUserId(Long userId);
}
