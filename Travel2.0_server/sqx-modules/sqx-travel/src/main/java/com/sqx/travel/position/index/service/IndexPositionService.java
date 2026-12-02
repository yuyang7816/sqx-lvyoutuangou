package com.sqx.travel.position.index.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.position.index.domain.bo.*;
import com.sqx.travel.position.index.domain.vo.IndexPositionVo;

/**
 * 首页位置配置 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-24 13:29:10
 */
public interface IndexPositionService {

    void saveInfo(IndexPositionSaveBo indexPositionSaveBo);

    IPage<IndexPositionVo> pageInfo(IndexPositionPageBo indexPositionPageBo);

    IndexPositionVo info(IndexPositionInfoBo indexPositionInfoBo);

    void updateInfo(IndexPositionUpdateBo indexPositionUpdateBo);

    void delete(IndexPositionInfoBo indexPositionInfoBo);

    void saveTourAndPosition(TourAndPositionSaveBo tourAndPositionSaveBo);

    void deleteTourAndPosition(TourAndPositionSaveBo tourAndPositionSaveBo);
}
