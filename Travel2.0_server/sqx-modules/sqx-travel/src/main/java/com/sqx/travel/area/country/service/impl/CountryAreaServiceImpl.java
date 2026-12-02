package com.sqx.travel.area.country.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.travel.area.country.db.service.ICountryAreaService;
import com.sqx.travel.area.country.domain.bo.*;
import com.sqx.travel.area.country.domain.entity.CountryArea;
import com.sqx.travel.area.country.domain.vo.CountryAreaVo;
import com.sqx.travel.area.country.service.CountryAreaService;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * 国家表 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 14:23:27
 */
@Service
public class CountryAreaServiceImpl implements CountryAreaService {

    @Resource
    private ICountryAreaService iCountryAreaService;

    @Override
    public void saveInfo(CountryAreaSaveBo countryAreaSaveBo) {
        CountryArea countryArea = new CountryArea();
        BeanUtils.copyProperties(countryAreaSaveBo, countryArea);

        iCountryAreaService.save(countryArea);
    }

    @Override
    public IPage<CountryAreaVo> pageInfo(CountryAreaPageBo countryAreaPageBo) {
        Page<CountryArea> initPage = PageUtil.initPage(countryAreaPageBo.getPage(), countryAreaPageBo.getLimit());

        QueryWrapper<CountryArea> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByDesc(CountryArea::getCreateTime);

        IPage<CountryArea> iPage = iCountryAreaService.page(initPage, queryWrapper);
        List<CountryAreaVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (CountryArea record : iPage.getRecords()) {
                CountryAreaVo vo = new CountryAreaVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<CountryAreaVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public CountryAreaVo info(CountryAreaInfoBo countryAreaInfoBo) {
        CountryArea countryArea = iCountryAreaService.getById(countryAreaInfoBo.getId());
        if (Objects.isNull(countryArea)) {
            throw new BizException("信息不存在");
        }

        CountryAreaVo vo = new CountryAreaVo();
        BeanUtils.copyProperties(countryArea, vo);
        return vo;
    }

    @Override
    public void updateInfo(CountryAreaUpdateBo countryAreaUpdateBo) {
        CountryArea countryArea = new CountryArea();
        BeanUtils.copyProperties(countryAreaUpdateBo, countryArea);

        iCountryAreaService.updateById(countryArea);
    }

    @Override
    public void delete(CountryAreaInfoBo countryAreaInfoBo) {
        iCountryAreaService.removeById(countryAreaInfoBo.getId());
    }

    @Override
    public List<CountryAreaVo> list(CountryAreaListBo countryAreaListBo) {
        QueryWrapper<CountryArea> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(countryAreaListBo.getCountryName()), CountryArea::getCountryName, countryAreaListBo.getCountryName());

        List<CountryArea> countryAreaList = iCountryAreaService.list(queryWrapper);
        List<CountryAreaVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(countryAreaList)) {
            for (CountryArea countryArea : countryAreaList) {
                CountryAreaVo vo = new CountryAreaVo();
                BeanUtils.copyProperties(countryArea, vo);

                voList.add(vo);
            }
        }

        voList.sort(Comparator.comparing(CountryAreaVo::getEnglishName));
        return voList;
    }
}
