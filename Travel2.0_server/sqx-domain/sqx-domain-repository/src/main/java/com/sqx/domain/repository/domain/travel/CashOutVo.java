package com.sqx.domain.repository.domain.travel;

import com.sqx.domain.repository.entity.sys.CashOut;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/9/30
 */
@Data
public class CashOutVo extends CashOut {

    @ApiModelProperty(value = "用户名")
    private String userName;

    @ApiModelProperty(value = "手机号")
    private String phone;

    @ApiModelProperty(value = "头像")
    private String avatar;

    @Schema(description = "账户名称")
    private String accountName;

    @Schema(description = "账户")
    private String accountNumber;
}
