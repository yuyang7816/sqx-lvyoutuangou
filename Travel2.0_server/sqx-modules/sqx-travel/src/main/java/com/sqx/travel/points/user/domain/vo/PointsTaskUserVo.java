package com.sqx.travel.points.user.domain.vo;

import com.sqx.travel.points.user.domain.entity.PointsTaskUser;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-23 10:11:01
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PointsTaskUserVo extends PointsTaskUser {
    /**
     *   u.user_name,
     *   u.phone,
     *   u.avatar,
     *   pt.`code`,
     *   pt.`name` AS taskName,
     *   pt.description AS taskDescription,
     *   pt.type AS taskType
     * FROM
     */

    @ApiModelProperty("用户姓名")
    private String userName;

    @ApiModelProperty("手机号")
    private String phone;

    @ApiModelProperty("头像")
    private String avatar;

    @ApiModelProperty("code")
    private String code;

    @ApiModelProperty("任务名称")
    private String taskName;

    @ApiModelProperty("任务描述")
    private String taskDescription;

    @ApiModelProperty("任务类型 类型 1:每日任务 2:一次性任务")
    private String taskType;
}
