package com.sqx.travel.publication.record.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 发布次数明细
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-18 10:35:34
 */
@Getter
@Setter
@TableName("publication_record")
@Schema(name = "PublicationRecord", description = "发布次数明细")
public class PublicationRecord implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "标题")
    @TableField("title")
    private String title;

    @Schema(description = "内容")
    @TableField("content")
    private String content;

    @Schema(description = "次数")
    @TableField("num")
    private Integer num;

    @Schema(description = "关联的id（旅游基本信息id）")
    @TableField("data_id")
    private Long dataId;

    @Schema(description = "次数流向 1=增加 2=减少")
    @TableField("direction")
    private Integer direction;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
