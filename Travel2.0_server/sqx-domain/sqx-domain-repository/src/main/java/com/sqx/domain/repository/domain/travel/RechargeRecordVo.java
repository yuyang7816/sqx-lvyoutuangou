package com.sqx.domain.repository.domain.travel;

import com.sqx.domain.repository.entity.sys.PayDetails;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/9/4
 */
@Data
public class RechargeRecordVo extends PayDetails {

    @ApiModelProperty("用户名称")
    private String userName;
}
