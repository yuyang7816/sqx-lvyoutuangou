package com.sqx.travel.area.china.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-25 10:31:16
 */
@Data
public class ChinaAreaUpdateBo {

    @Schema(description = "")
    private Integer id;

    @Schema(description = "层级")
    private Byte level;
    @Schema(description = "父级行政代码")
    private Integer parentCode;
    @Schema(description = "行政代码")
    private Integer areaCode;
    @Schema(description = "邮政编码")
    private Integer zipCode;
    @Schema(description = "区号")
    private String cityCode;
    @Schema(description = "名称")
    private String name;
    @Schema(description = "简称")
    private String shortName;
    @Schema(description = "组合名")
    private String mergerName;
    @Schema(description = "拼音")
    private String pinyin;
    @Schema(description = "经度")
    private BigDecimal lng;
    @Schema(description = "纬度")
    private BigDecimal lat;

    @Schema(description = "封面")
    private String cover;

    @Schema(description = "相册，逗号分割")
    private String album;
}
