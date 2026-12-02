package com.sqx.travel.publication.record.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-18 10:35:34
 */
@Data
public class PublicationRecordUpdateBo {

    @Schema(description = "id")
    private Long id;
    @Schema(description = "用户ID")
    private Long userId;
    @Schema(description = "标题")
    private String title;
    @Schema(description = "内容")
    private String content;
    @Schema(description = "次数")
    private Integer num;
    @Schema(description = "关联的id（旅游基本信息id）")
    private Long dataId;
    @Schema(description = "次数流向 1=增加 2=减少")
    private Boolean direction;
}
