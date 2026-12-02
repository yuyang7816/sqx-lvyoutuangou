package com.sqx.travel.position.tour.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.travel.position.tour.domain.bo.PageBaseInfoBo;
import com.sqx.travel.position.tour.domain.entity.IndexPositionTour;
import com.sqx.domain.repository.domain.travel.TravelBaseInfoVo;
import com.sqx.domain.repository.domain.travel.PageBaseInfoVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 首页位置团游关联表 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-24 13:29:30
 */
public interface IndexPositionTourMapper extends BaseMapper<IndexPositionTour> {

    List<TravelBaseInfoVo> listPositionTour(@Param("indexPositionId") Long indexPositionId);

    IPage<PageBaseInfoVo> pageBaseInfo(Page<PageBaseInfoVo> initPage, @Param("param") PageBaseInfoBo pageBaseInfoBo);
}
