package com.sqx.travel.position.tour.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * 首页位置团游关联表
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-24 13:29:30
 */
@Getter
@Setter
@TableName("index_position_tour")
@Schema(name = "IndexPositionTour", description = "首页位置团游关联表")
public class IndexPositionTour implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "位置id")
    @TableField("index_position_id")
    private Long indexPositionId;

    @Schema(description = "团游id")
    @TableField("travel_base_id")
    private Long travelBaseId;

}
