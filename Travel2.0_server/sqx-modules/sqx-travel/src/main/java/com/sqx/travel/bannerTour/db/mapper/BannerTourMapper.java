package com.sqx.travel.bannerTour.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.travel.bannerTour.domain.bo.BannerTourPageBo;
import com.sqx.travel.bannerTour.domain.entity.BannerTour;
import com.sqx.travel.bannerTour.domain.vo.BannerTourVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * banner旅游关联表 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-06 15:46:33
 */
public interface BannerTourMapper extends BaseMapper<BannerTour> {

    IPage<BannerTourVo> pageInfo(Page<BannerTour> initPage, @Param("param") BannerTourPageBo bannerTourPageBo);
}
