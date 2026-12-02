package com.sqx.travel.bannerTour.db.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.travel.bannerTour.domain.bo.BannerTourPageBo;
import com.sqx.travel.bannerTour.domain.entity.BannerTour;
import com.sqx.travel.bannerTour.domain.vo.BannerTourVo;

/**
 * <p>
 * banner旅游关联表 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-06 15:46:33
 */
public interface IBannerTourService extends IService<BannerTour> {

    IPage<BannerTourVo> pageInfo(Page<BannerTour> initPage, BannerTourPageBo bannerTourPageBo);
}
