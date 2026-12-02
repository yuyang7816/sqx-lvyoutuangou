package com.sqx.travel.area.country.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 国家表
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 14:23:27
 */
@Getter
@Setter
@TableName("country_area")
@Schema(name = "CountryArea", description = "国家表")
public class CountryArea implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "国家名称")
    @TableField("country_name")
    private String countryName;

    @Schema(description = "国家英文名")
    @TableField("english_name")
    private String englishName;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

    @Schema(description = "封面")
    private String cover;

    @Schema(description = "相册，逗号分割")
    private String album;

}
