package com.sqx.domain.repository.domain.travel;

import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.travel.SelfOrder;
import com.sqx.domain.repository.entity.travel.TravelBaseInfo;
import com.sqx.domain.repository.entity.travel.TravelTalk;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Data
public class TravelTalkInfoVo extends TravelTalk {
    /**
     * 用户姓名
     */
    private String userName;

    /**
     * 用户头像
     */
    private String userAvatar;

    /**
     * 团游基本信息
     */
    private TravelBaseInfo travelBaseInfo;

    /**
     * 评论列表
     */
    private List<CommentVo> commentList;

    @Schema(description = "是否点赞")
    private Boolean hasGood;

    @Schema(description = "发布人信息")
    private UserEntity userEntity;

    @Schema(description = "点赞数")
    private Long goodTalkCount;

    @Schema(description = "是否关注")
    private Boolean hasFollow;

    @Schema(description = "订单信息")
    private SelfOrder orderInfo;
}
