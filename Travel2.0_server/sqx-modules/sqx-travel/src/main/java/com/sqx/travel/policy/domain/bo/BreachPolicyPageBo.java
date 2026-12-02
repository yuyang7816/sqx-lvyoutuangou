package com.sqx.travel.policy.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-12-18 16:07:54
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class BreachPolicyPageBo extends PageParam {

    @Schema(description = "1=用户 2=商家")
    @TableField("type")
    private Integer type;
}
