package com.sqx.travel.bannerTour.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-06 15:46:33
 */
@Data
public class BannerTourUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "banner id")
    private Long bannerId;

    @Schema(description = "旅游ID")
    private Long tourId;

}
