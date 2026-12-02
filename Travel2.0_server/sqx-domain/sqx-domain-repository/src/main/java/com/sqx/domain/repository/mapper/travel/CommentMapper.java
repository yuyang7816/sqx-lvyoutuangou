package com.sqx.domain.repository.mapper.travel;

import com.sqx.domain.repository.domain.travel.CommentVo;
import com.sqx.domain.repository.entity.travel.Comment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【comment】的数据库操作Mapper
* @createDate 2024-08-07 13:25:11
* @Entity com.sqx.domain.repository.entity.travel.Comment
*/
public interface CommentMapper extends BaseMapper<Comment> {

    List<CommentVo> getTalkCommentList(@Param("talkId") Long talkId);

    List<Comment> listByFirmUserId(@Param("userId") Long userId);
}




