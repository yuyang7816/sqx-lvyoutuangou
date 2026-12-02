package com.sqx.travel.sign.record.domain.vo;

import com.sqx.travel.sign.record.domain.entity.SignInRecord;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-14 16:57:09
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class SignInRecordVo extends SignInRecord{

    @Schema(description = "用户姓名")
    private String userName;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "头像")
    private String avatar;
}
