package com.sqx.travel.position.tour.db.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.travel.position.tour.db.mapper.IndexPositionTourMapper;
import com.sqx.travel.position.tour.db.service.IIndexPositionTourService;
import com.sqx.travel.position.tour.domain.bo.PageBaseInfoBo;
import com.sqx.travel.position.tour.domain.entity.IndexPositionTour;
import com.sqx.domain.repository.domain.travel.PageBaseInfoVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 首页位置团游关联表 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-24 13:29:30
 */
@Service
public class IIndexPositionTourServiceImpl extends ServiceImpl<IndexPositionTourMapper, IndexPositionTour> implements IIndexPositionTourService {

    @Resource
    private IndexPositionTourMapper indexPositionTourMapper;

    @Override
    public IPage<PageBaseInfoVo> pageBaseInfo(Page<PageBaseInfoVo> initPage, PageBaseInfoBo pageBaseInfoBo) {
        return indexPositionTourMapper.pageBaseInfo(initPage, pageBaseInfoBo);
    }
}
