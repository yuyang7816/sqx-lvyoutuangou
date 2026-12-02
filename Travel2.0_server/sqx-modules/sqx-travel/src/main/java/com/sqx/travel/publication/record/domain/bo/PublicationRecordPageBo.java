package com.sqx.travel.publication.record.domain.bo;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-18 10:35:34
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PublicationRecordPageBo extends PageParam {

    @Schema(description = "用户ID")
    private Long userId;
}
