package com.sqx.travel.bannerTour.domain.vo;

import com.sqx.domain.repository.entity.travel.TravelBaseInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-06 15:46:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class BannerTourVo extends TravelBaseInfo {

    @Schema(description = "记录ID")
    private Long bId;
}
