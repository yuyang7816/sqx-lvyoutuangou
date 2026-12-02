package com.sqx.travel.bannerTour.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.travel.bannerTour.db.service.IBannerTourService;
import com.sqx.travel.bannerTour.domain.bo.BannerTourInfoBo;
import com.sqx.travel.bannerTour.domain.bo.BannerTourPageBo;
import com.sqx.travel.bannerTour.domain.bo.BannerTourSaveBo;
import com.sqx.travel.bannerTour.domain.bo.BannerTourUpdateBo;
import com.sqx.travel.bannerTour.domain.entity.BannerTour;
import com.sqx.travel.bannerTour.domain.vo.BannerTourVo;
import com.sqx.travel.bannerTour.service.BannerTourService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * banner旅游关联表 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-06 15:46:33
 */
@Service
public class BannerTourServiceImpl implements BannerTourService {

    @Resource
    private IBannerTourService iBannerTourService;

    @Override
    public void saveInfo(BannerTourSaveBo bannerTourSaveBo) {
        BannerTour bannerTour = new BannerTour();
        BeanUtils.copyProperties(bannerTourSaveBo, bannerTour);

        iBannerTourService.save(bannerTour);
    }

    @Override
    public IPage<BannerTourVo> pageInfo(BannerTourPageBo bannerTourPageBo) {
        Page<BannerTour> initPage = PageUtil.initPage(bannerTourPageBo.getPage(), bannerTourPageBo.getLimit());

        IPage<BannerTourVo> voIPage = iBannerTourService.pageInfo(initPage, bannerTourPageBo);
        return voIPage;
    }

    @Override
    public BannerTourVo info(BannerTourInfoBo bannerTourInfoBo) {
        BannerTour bannerTour = iBannerTourService.getById(bannerTourInfoBo.getId());
        if (Objects.isNull(bannerTour)) {
            throw new BizException("信息不存在");
        }

        BannerTourVo vo = new BannerTourVo();
        BeanUtils.copyProperties(bannerTour, vo);
        return vo;
    }

    @Override
    public void updateInfo(BannerTourUpdateBo bannerTourUpdateBo) {
        BannerTour bannerTour = new BannerTour();
        BeanUtils.copyProperties(bannerTourUpdateBo, bannerTour);

        iBannerTourService.updateById(bannerTour);
    }

    @Override
    public void delete(BannerTourInfoBo bannerTourInfoBo) {
        iBannerTourService.removeById(bannerTourInfoBo.getId());
    }
}
