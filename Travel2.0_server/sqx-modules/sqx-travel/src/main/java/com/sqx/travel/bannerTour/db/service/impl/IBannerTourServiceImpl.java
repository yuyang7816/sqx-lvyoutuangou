package com.sqx.travel.bannerTour.db.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.travel.bannerTour.db.mapper.BannerTourMapper;
import com.sqx.travel.bannerTour.db.service.IBannerTourService;
import com.sqx.travel.bannerTour.domain.bo.BannerTourPageBo;
import com.sqx.travel.bannerTour.domain.entity.BannerTour;
import com.sqx.travel.bannerTour.domain.vo.BannerTourVo;
import org.springframework.stereotype.Service;

/**
 * <p>
 * banner旅游关联表 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-06 15:46:33
 */
@Service
public class IBannerTourServiceImpl extends ServiceImpl<BannerTourMapper, BannerTour> implements IBannerTourService {

    @Override
    public IPage<BannerTourVo> pageInfo(Page<BannerTour> initPage, BannerTourPageBo bannerTourPageBo) {
        return this.baseMapper.pageInfo(initPage, bannerTourPageBo);
    }
}
