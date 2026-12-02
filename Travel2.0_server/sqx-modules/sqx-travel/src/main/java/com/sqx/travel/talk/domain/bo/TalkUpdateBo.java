package com.sqx.travel.talk.domain.bo;

import lombok.Data;

/**
 * @author chengming
 * @since 2024/8/7
 */
@Data
public class TalkUpdateBo {

    /**
     * id
     */
    private Long talkId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 内容
     */
    private String content;

    /**
     * 图片
     */
    private String img;

    /**
     * 语音文件
     */
    private String auditContent;

    /**
     * 视频地址
     */
    private String videoUrl;

    /**
     * 团游id
     */
    private Long baseInfoId;

    /**
     * 城市
     */
    private String city;

    /**
     * 地址
     */
    private String address;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 区划
     */
    private String district;

    /**
     * 省
     */
    private String province;

    /**
     * 是否推荐
     */
    private Integer isRecommend;
}
