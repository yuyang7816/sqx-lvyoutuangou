package com.sqx.travel.bannerTour.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.bannerTour.domain.bo.BannerTourInfoBo;
import com.sqx.travel.bannerTour.domain.bo.BannerTourPageBo;
import com.sqx.travel.bannerTour.domain.bo.BannerTourSaveBo;
import com.sqx.travel.bannerTour.domain.bo.BannerTourUpdateBo;
import com.sqx.travel.bannerTour.domain.vo.BannerTourVo;

/**
 * banner旅游关联表 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-06 15:46:33
 */
public interface BannerTourService {

    void saveInfo(BannerTourSaveBo bannerTourSaveBo);

    IPage<BannerTourVo> pageInfo(BannerTourPageBo bannerTourPageBo);

    BannerTourVo info(BannerTourInfoBo bannerTourInfoBo);

    void updateInfo(BannerTourUpdateBo bannerTourUpdateBo);

    void delete(BannerTourInfoBo bannerTourInfoBo);
}
