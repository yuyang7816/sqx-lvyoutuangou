package com.sqx.travel.area.china.domain.bo;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-25 10:31:16
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ChinaAreaPageBo extends PageParam {
    @Schema(description = "父级行政代码")
    private Integer parentCode;
}
