package com.sqx.travel.messages.domain.bo;

import com.sqx.common.core.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-15 16:28:04
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MessagesPageBo extends PageParam {

    @Schema(description = "消息类型: 1=系统公告, 2=用户消息")
    private Integer type;

    @Schema(description = "接收用户ID")
    private Long userId;

    @Schema(description = "用户名称")
    private String userName;
}
