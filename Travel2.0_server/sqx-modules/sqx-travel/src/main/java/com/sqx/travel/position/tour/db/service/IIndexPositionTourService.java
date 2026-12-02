package com.sqx.travel.position.tour.db.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.travel.position.tour.domain.bo.PageBaseInfoBo;
import com.sqx.travel.position.tour.domain.entity.IndexPositionTour;
import com.sqx.domain.repository.domain.travel.PageBaseInfoVo;

/**
 * <p>
 * 首页位置团游关联表 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-24 13:29:30
 */
public interface IIndexPositionTourService extends IService<IndexPositionTour> {

    IPage<PageBaseInfoVo> pageBaseInfo(Page<PageBaseInfoVo> initPage, PageBaseInfoBo pageBaseInfoBo);
}
