package com.sqx.travel.position.tour.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.service.travel.ITravelBaseInfoService;
import com.sqx.travel.position.tour.db.service.IIndexPositionTourService;
import com.sqx.travel.position.tour.domain.bo.*;
import com.sqx.travel.position.tour.domain.entity.IndexPositionTour;
import com.sqx.travel.position.tour.domain.vo.IndexPositionTourVo;
import com.sqx.domain.repository.domain.travel.PageBaseInfoVo;
import com.sqx.travel.position.tour.service.IndexPositionTourService;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 首页位置团游关联表 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-24 13:29:30
 */
@Service
public class IndexPositionTourServiceImpl implements IndexPositionTourService {

    @Resource
    private IIndexPositionTourService iIndexPositionTourService;
    @Resource
    private ITravelBaseInfoService iTravelBaseInfoService;

    @Override
    public void saveInfo(IndexPositionTourSaveBo indexPositionTourSaveBo) {
        IndexPositionTour indexPositionTour = new IndexPositionTour();
        BeanUtils.copyProperties(indexPositionTourSaveBo, indexPositionTour);

        iIndexPositionTourService.save(indexPositionTour);
    }

    @Override
    public IPage<IndexPositionTourVo> pageInfo(IndexPositionTourPageBo indexPositionTourPageBo) {
        Page<IndexPositionTour> initPage = PageUtil.initPage(indexPositionTourPageBo.getPage(), indexPositionTourPageBo.getLimit());

        QueryWrapper<IndexPositionTour> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda();

        IPage<IndexPositionTour> iPage = iIndexPositionTourService.page(initPage, queryWrapper);
        List<IndexPositionTourVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (IndexPositionTour record : iPage.getRecords()) {
                IndexPositionTourVo vo = new IndexPositionTourVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<IndexPositionTourVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public IndexPositionTourVo info(IndexPositionTourInfoBo indexPositionTourInfoBo) {
        IndexPositionTour indexPositionTour = iIndexPositionTourService.getById(indexPositionTourInfoBo.getId());
        if (Objects.isNull(indexPositionTour)) {
            throw new BizException("信息不存在");
        }

        IndexPositionTourVo vo = new IndexPositionTourVo();
        BeanUtils.copyProperties(indexPositionTour, vo);
        return vo;
    }

    @Override
    public void updateInfo(IndexPositionTourUpdateBo indexPositionTourUpdateBo) {
        IndexPositionTour indexPositionTour = new IndexPositionTour();
        BeanUtils.copyProperties(indexPositionTourUpdateBo, indexPositionTour);

        iIndexPositionTourService.updateById(indexPositionTour);
    }

    @Override
    public void delete(IndexPositionTourInfoBo indexPositionTourInfoBo) {
        iIndexPositionTourService.removeById(indexPositionTourInfoBo.getId());
    }

    @Override
    public IPage<PageBaseInfoVo> pageBaseInfo(PageBaseInfoBo pageBaseInfoBo) {
        Page<PageBaseInfoVo> initPage = PageUtil.initPage(pageBaseInfoBo.getPage(), pageBaseInfoBo.getLimit());
        IPage<PageBaseInfoVo> voIPage = iIndexPositionTourService.pageBaseInfo(initPage, pageBaseInfoBo);

        return voIPage;
    }
}
