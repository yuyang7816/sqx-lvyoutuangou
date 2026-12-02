package com.sqx.travel.area.country.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.travel.area.country.domain.bo.*;
import com.sqx.travel.area.country.domain.vo.CountryAreaVo;

import java.util.List;

/**
 * 国家表 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 14:23:27
 */
public interface CountryAreaService {

    void saveInfo(CountryAreaSaveBo countryAreaSaveBo);

    IPage<CountryAreaVo> pageInfo(CountryAreaPageBo countryAreaPageBo);

    CountryAreaVo info(CountryAreaInfoBo countryAreaInfoBo);

    void updateInfo(CountryAreaUpdateBo countryAreaUpdateBo);

    void delete(CountryAreaInfoBo countryAreaInfoBo);

    List<CountryAreaVo> list(CountryAreaListBo countryAreaListBo);
}
