package com.sqx.travel.area.china.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.travel.area.china.db.mapper.ChinaAreaMapper;
import com.sqx.travel.area.china.db.service.IChinaAreaService;
import com.sqx.travel.area.china.domain.bo.*;
import com.sqx.travel.area.china.domain.entity.ChinaArea;
import com.sqx.travel.area.china.domain.vo.ChinaAreaVo;
import com.sqx.travel.area.china.service.ChinaAreaService;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 中国行政地区表 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-25 10:31:16
 */
@Service
public class ChinaAreaServiceImpl implements ChinaAreaService {

    @Resource
    private IChinaAreaService iChinaAreaService;
    @Resource
    private ChinaAreaMapper chinaAreaMapper;

    @Override
    public void saveInfo(ChinaAreaSaveBo chinaAreaSaveBo) {
        ChinaArea chinaArea = new ChinaArea();
        BeanUtils.copyProperties(chinaAreaSaveBo, chinaArea);

        iChinaAreaService.save(chinaArea);
    }

    @Override
    public IPage<ChinaAreaVo> pageInfo(ChinaAreaPageBo chinaAreaPageBo) {
        Page<ChinaArea> initPage = PageUtil.initPage(chinaAreaPageBo.getPage(), chinaAreaPageBo.getLimit());

        QueryWrapper<ChinaArea> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(chinaAreaPageBo.getParentCode()), ChinaArea::getParentCode, chinaAreaPageBo.getParentCode());

        IPage<ChinaArea> iPage = iChinaAreaService.page(initPage, queryWrapper);
        List<ChinaAreaVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (ChinaArea record : iPage.getRecords()) {
                ChinaAreaVo vo = new ChinaAreaVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<ChinaAreaVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public ChinaAreaVo info(ChinaAreaInfoBo chinaAreaInfoBo) {
        ChinaArea chinaArea = iChinaAreaService.getById(chinaAreaInfoBo.getId());
        if (Objects.isNull(chinaArea)) {
            throw new BizException("信息不存在");
        }

        ChinaAreaVo vo = new ChinaAreaVo();
        BeanUtils.copyProperties(chinaArea, vo);
        return vo;
    }

    @Override
    public void updateInfo(ChinaAreaUpdateBo chinaAreaUpdateBo) {
        ChinaArea chinaArea = new ChinaArea();
        BeanUtils.copyProperties(chinaAreaUpdateBo, chinaArea);

        iChinaAreaService.updateById(chinaArea);
    }

    @Override
    public void delete(ChinaAreaInfoBo chinaAreaInfoBo) {
        iChinaAreaService.removeById(chinaAreaInfoBo.getId());
    }

    @Override
    public List<ChinaAreaVo> city(ChinaAreaCityBo chinaAreaCityBo) {
        List<ChinaAreaVo> voList = chinaAreaMapper.city(chinaAreaCityBo);

        return voList;
    }

    @Override
    public void addAlbum(AddAlbumBo addAlbumBo) {
        ChinaArea chinaArea = iChinaAreaService.getById(addAlbumBo.getId());
        if (Objects.isNull(chinaArea)) {
            throw new BizException("城市信息不存在");
        }

        String imageStr = String.join(",", addAlbumBo.getImageList());

        if (StringUtils.isBlank(chinaArea.getAlbum())) {
            // 首次添加
            chinaArea.setAlbum(imageStr);
        } else {
            chinaArea.setAlbum(chinaArea.getAlbum() + "," + imageStr);
        }

        iChinaAreaService.updateById(chinaArea);
    }
}
