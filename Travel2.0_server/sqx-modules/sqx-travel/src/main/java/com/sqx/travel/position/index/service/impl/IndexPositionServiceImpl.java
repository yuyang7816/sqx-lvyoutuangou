package com.sqx.travel.position.index.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.domain.repository.domain.travel.TravelBaseInfoVo;
import com.sqx.domain.repository.entity.travel.TravelApplyInfo;
import com.sqx.domain.repository.service.travel.ITravelApplyInfoService;
import com.sqx.travel.position.index.db.service.IIndexPositionService;
import com.sqx.travel.position.index.domain.bo.*;
import com.sqx.travel.position.index.domain.entity.IndexPosition;
import com.sqx.travel.position.index.domain.vo.IndexPositionVo;
import com.sqx.travel.position.index.service.IndexPositionService;
import com.sqx.travel.position.tour.db.mapper.IndexPositionTourMapper;
import com.sqx.travel.position.tour.db.service.IIndexPositionTourService;
import com.sqx.travel.position.tour.domain.entity.IndexPositionTour;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 首页位置配置 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-24 13:29:10
 */
@Service
public class IndexPositionServiceImpl implements IndexPositionService {

    @Resource
    private IIndexPositionService iIndexPositionService;
    @Resource
    private IIndexPositionTourService iIndexPositionTourService;
    @Resource
    private IndexPositionTourMapper indexPositionTourMapper;
    @Resource
    private ITravelApplyInfoService iTravelApplyInfoService;

    @Override
    public void saveInfo(IndexPositionSaveBo indexPositionSaveBo) {
        IndexPosition indexPosition = new IndexPosition();
        BeanUtils.copyProperties(indexPositionSaveBo, indexPosition);

        iIndexPositionService.save(indexPosition);
    }

    @Override
    public IPage<IndexPositionVo> pageInfo(IndexPositionPageBo indexPositionPageBo) {
        Page<IndexPosition> initPage = PageUtil.initPage(indexPositionPageBo.getPage(), indexPositionPageBo.getLimit());

        QueryWrapper<IndexPosition> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(indexPositionPageBo.getParentId()), IndexPosition::getParentId, indexPositionPageBo.getParentId())
                .eq(Objects.nonNull(indexPositionPageBo.getCode()), IndexPosition::getCode, indexPositionPageBo.getCode())
                .orderByDesc(IndexPosition::getCreateTime);

        IPage<IndexPosition> iPage = iIndexPositionService.page(initPage, queryWrapper);
        List<IndexPositionVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (IndexPosition record : iPage.getRecords()) {
                IndexPositionVo vo = new IndexPositionVo();
                BeanUtils.copyProperties(record, vo);

                // 查询位置下的团游列表
                List<TravelBaseInfoVo> travelBaseInfoList = indexPositionTourMapper.listPositionTour(record.getId());
                for (TravelBaseInfoVo travelBaseInfoVo : travelBaseInfoList) {
                    long count = iTravelApplyInfoService.count(new LambdaQueryWrapper<TravelApplyInfo>().eq(TravelApplyInfo::getBaseInfoId, travelBaseInfoVo.getId()));
                    travelBaseInfoVo.setApplyCount(count);
                }

                vo.setPositionTours(travelBaseInfoList);

                voList.add(vo);
            }
        }

        IPage<IndexPositionVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public IndexPositionVo info(IndexPositionInfoBo indexPositionInfoBo) {
        IndexPosition indexPosition = iIndexPositionService.getById(indexPositionInfoBo.getId());
        if (Objects.isNull(indexPosition)) {
            throw new BizException("信息不存在");
        }

        IndexPositionVo vo = new IndexPositionVo();
        BeanUtils.copyProperties(indexPosition, vo);

        // 查询下级位置
        LambdaQueryWrapper<IndexPosition> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(IndexPosition::getParentId, indexPositionInfoBo.getId());
        List<IndexPosition> indexPositions = iIndexPositionService.list(queryWrapper);
        vo.setChildren(indexPositions);
        return vo;
    }

    @Override
    public void updateInfo(IndexPositionUpdateBo indexPositionUpdateBo) {
        IndexPosition indexPosition = new IndexPosition();
        BeanUtils.copyProperties(indexPositionUpdateBo, indexPosition);

        iIndexPositionService.updateById(indexPosition);
    }

    @Override
    public void delete(IndexPositionInfoBo indexPositionInfoBo) {
        // 查看还有没有下级
        LambdaQueryWrapper<IndexPosition> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(IndexPosition::getParentId, indexPositionInfoBo.getId());
        boolean exists = iIndexPositionService.exists(queryWrapper);
        if (exists) {
            throw new BizException("下级还有位置，请先删除下级位置");
        }

        iIndexPositionService.removeById(indexPositionInfoBo.getId());
    }

    @Override
    public void saveTourAndPosition(TourAndPositionSaveBo tourAndPositionSaveBo) {
        IndexPositionTour indexPositionTour = new IndexPositionTour();
        indexPositionTour.setIndexPositionId(tourAndPositionSaveBo.getIndexPositionId());
        indexPositionTour.setTravelBaseId(tourAndPositionSaveBo.getTourId());

        iIndexPositionTourService.save(indexPositionTour);
    }

    @Override
    public void deleteTourAndPosition(TourAndPositionSaveBo tourAndPositionSaveBo) {
        LambdaQueryWrapper<IndexPositionTour> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(IndexPositionTour::getIndexPositionId, tourAndPositionSaveBo.getIndexPositionId())
                .eq(IndexPositionTour::getTravelBaseId, tourAndPositionSaveBo.getTourId());

        indexPositionTourMapper.delete(queryWrapper);
    }
}
