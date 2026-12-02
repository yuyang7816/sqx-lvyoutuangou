package com.sqx.travel.bannerTour.domain.bo;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-06 15:46:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class BannerTourPageBo extends PageParam {

    @Schema(description = "banner id")
    private Long bannerId;

    @Schema(description = "旅游ID")
    private Long tourId;

    private String city;

    @Schema(description = "排序字段 price")
    private String sortFiled;

    @Schema(description = "排序类型 asc desc")
    private String sortType;
}
