package com.sqx.travel.position.tour.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.position.tour.domain.bo.*;
import com.sqx.travel.position.tour.domain.vo.IndexPositionTourVo;
import com.sqx.domain.repository.domain.travel.PageBaseInfoVo;

/**
 * 首页位置团游关联表 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-24 13:29:30
 */
public interface IndexPositionTourService {

    void saveInfo(IndexPositionTourSaveBo indexPositionTourSaveBo);

    IPage<IndexPositionTourVo> pageInfo(IndexPositionTourPageBo indexPositionTourPageBo);

    IndexPositionTourVo info(IndexPositionTourInfoBo indexPositionTourInfoBo);

    void updateInfo(IndexPositionTourUpdateBo indexPositionTourUpdateBo);

    void delete(IndexPositionTourInfoBo indexPositionTourInfoBo);

    IPage<PageBaseInfoVo> pageBaseInfo(PageBaseInfoBo pageBaseInfoBo);
}
