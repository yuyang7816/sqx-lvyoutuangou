package com.sqx.travel.position.index.domain.vo;

import com.sqx.domain.repository.domain.travel.TravelBaseInfoVo;
import com.sqx.travel.position.index.domain.entity.IndexPosition;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-24 13:29:10
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class IndexPositionVo extends IndexPosition {

    @Schema(description = "位置下的团游信息列表")
    private List<TravelBaseInfoVo> positionTours;

    @Schema(description = "下级位置")
    private List<IndexPosition> children;
}
