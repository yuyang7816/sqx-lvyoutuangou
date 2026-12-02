package com.sqx.travel.area.country.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 14:23:27
 */
@Data
public class CountryAreaUpdateBo {

    @Schema(description = "主键ID")
    private Long id;
    @Schema(description = "国家名称")
    private String countryName;
    @Schema(description = "国家英文名")
    private String englishName;

    @Schema(description = "封面")
    private String cover;

    @Schema(description = "相册，逗号分割")
    private String album;
}
