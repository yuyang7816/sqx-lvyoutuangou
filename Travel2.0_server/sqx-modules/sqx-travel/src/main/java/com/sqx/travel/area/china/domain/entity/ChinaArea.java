package com.sqx.travel.area.china.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 中国行政地区表
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-25 10:31:16
 */
@Getter
@Setter
@TableName("china_area")
@Schema(name = "ChinaArea", description = "中国行政地区表")
public class ChinaArea implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @Schema(description = "层级")
    @TableField("level")
    private Integer level;

    @Schema(description = "父级行政代码")
    @TableField("parent_code")
    private Integer parentCode;

    @Schema(description = "行政代码")
    @TableField("area_code")
    private Integer areaCode;

    @Schema(description = "邮政编码")
    @TableField("zip_code")
    private Integer zipCode;

    @Schema(description = "区号")
    @TableField("city_code")
    private String cityCode;

    @Schema(description = "名称")
    @TableField("name")
    private String name;

    @Schema(description = "简称")
    @TableField("short_name")
    private String shortName;

    @Schema(description = "组合名")
    @TableField("merger_name")
    private String mergerName;

    @Schema(description = "拼音")
    @TableField("pinyin")
    private String pinyin;

    @Schema(description = "经度")
    @TableField("lng")
    private BigDecimal lng;

    @Schema(description = "纬度")
    @TableField("lat")
    private BigDecimal lat;

    @Schema(description = "封面")
    private String cover;

    @Schema(description = "相册，逗号分割")
    private String album;
}
