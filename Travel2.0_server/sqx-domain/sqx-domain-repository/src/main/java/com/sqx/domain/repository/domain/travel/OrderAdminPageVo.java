package com.sqx.domain.repository.domain.travel;

import com.sqx.domain.repository.entity.travel.SelfOrder;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/12/8
 */
@Data
public class OrderAdminPageVo extends SelfOrder {

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "年龄")
    private Integer age;

    @Schema(description = "性别 1男 2女")
    private Integer sex;

    @Schema(description = "团游标题")
    private String baseInfoTitle;

    @Schema(description = "团游标签，支持多个，以逗号分隔")
    private String tag;

    @Schema(description = "出发地")
    private String departurePlace;

    @Schema(description = "集合地点")
    private String assemblyPlace;

    @Schema(description = "城市类型 1国内 2境外")
    private Integer cityType;

    @Schema(description = "城市")
    private String city;

    @Schema(description = "企业名称")
    private String firmName;
}
