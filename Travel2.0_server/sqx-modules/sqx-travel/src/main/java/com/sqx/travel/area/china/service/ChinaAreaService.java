package com.sqx.travel.area.china.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.area.china.domain.bo.*;
import com.sqx.travel.area.china.domain.vo.ChinaAreaVo;

import java.util.List;

/**
 * 中国行政地区表 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-25 10:31:16
 */
public interface ChinaAreaService {

    void saveInfo(ChinaAreaSaveBo chinaAreaSaveBo);

    IPage<ChinaAreaVo> pageInfo(ChinaAreaPageBo chinaAreaPageBo);

    ChinaAreaVo info(ChinaAreaInfoBo chinaAreaInfoBo);

    void updateInfo(ChinaAreaUpdateBo chinaAreaUpdateBo);

    void delete(ChinaAreaInfoBo chinaAreaInfoBo);

    List<ChinaAreaVo> city(ChinaAreaCityBo chinaAreaCityBo);

    void addAlbum(AddAlbumBo addAlbumBo);
}
