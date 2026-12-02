package com.sqx.travel.tour.domain.bo;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/12/1
 */
@Data
public class TravelBaseInfoClassifyBo extends PageParam {

    @NotNull(message = "分类ID不能为空")
    @Schema(description = "分类ID 1=境外精品 2=好评榜单 3=免签出行 4=最新上架 5=境内精品 6=当季热门 7=国际路线")
    private Integer classify;
}
