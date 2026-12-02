package com.sqx.travel.firm.domain.vo;

import com.sqx.domain.repository.entity.app.UserEntity;
import com.sqx.domain.repository.entity.travel.TravelFirm;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/7/22
 */
@Data
public class TravelFirmVo extends TravelFirm {

    @Schema(description = "领队用户信息")
    private UserEntity userEntity;

    @Schema(description = "关注数")
    private Long followNum;

    @Schema(description = "粉丝数")
    private Long fansNum;

    @Schema(description = "获赞数")
    private Long likeNum;

    @Schema(description = "是否关注")
    private Boolean hasFollow;

    @Schema(description = "评分")
    private Double rate;

    @Schema(description = "评价数量")
    private Integer rateNum;
}
