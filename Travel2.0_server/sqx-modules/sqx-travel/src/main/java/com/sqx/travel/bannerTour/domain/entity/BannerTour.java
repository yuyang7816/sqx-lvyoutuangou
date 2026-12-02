package com.sqx.travel.bannerTour.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * banner旅游关联表
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-06 15:46:33
 */
@Getter
@Setter
@TableName("banner_tour")
@Schema(name = "BannerTour", description = "banner旅游关联表")
public class BannerTour implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
            @TableId(value = "id", type = IdType.AUTO)
                private Long id;

    @Schema(description = "banner id")
    @TableField("banner_id")
        private Long bannerId;

    @Schema(description = "旅游ID")
    @TableField("tour_id")
        private Long tourId;

}
