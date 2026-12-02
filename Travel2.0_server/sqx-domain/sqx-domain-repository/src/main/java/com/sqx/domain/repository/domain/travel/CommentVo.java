package com.sqx.domain.repository.domain.travel;

import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.travel.Comment;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2024/8/12
 */
@Data
public class CommentVo extends Comment {

    @Schema(description = "评论用户信息")
    private UserEntity userEntity;

    @Schema(description = "评论图片列表")
    private List<String> contentImgList;

    @Schema(description = "是否点赞")
    private Boolean hasGood;

    @Schema(description = "评论点赞数")
    private Long likeCount;
}
