package com.sqx.travel.demand.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.PageUtil;
import com.sqx.travel.demand.db.service.ITravelDemandService;
import com.sqx.travel.demand.domain.bo.TravelDemandInfoBo;
import com.sqx.travel.demand.domain.bo.TravelDemandPageBo;
import com.sqx.travel.demand.domain.bo.TravelDemandSaveBo;
import com.sqx.travel.demand.domain.bo.TravelDemandUpdateBo;
import com.sqx.travel.demand.domain.entity.TravelDemand;
import com.sqx.travel.demand.domain.vo.TravelDemandVo;
import com.sqx.travel.demand.service.TravelDemandService;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 用户路线需求 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 15:48:42
 */
@Service
public class TravelDemandServiceImpl implements TravelDemandService {

    @Resource
    private ITravelDemandService iTravelDemandService;

    @Override
    public void saveInfo(TravelDemandSaveBo travelDemandSaveBo) {
        TravelDemand travelDemand = new TravelDemand();
        BeanUtils.copyProperties(travelDemandSaveBo, travelDemand);

        iTravelDemandService.save(travelDemand);
    }

    @Override
    public IPage<TravelDemandVo> pageInfo(TravelDemandPageBo travelDemandPageBo) {
        Page<TravelDemand> initPage = PageUtil.initPage(travelDemandPageBo.getPage(), travelDemandPageBo.getLimit());

        QueryWrapper<TravelDemand> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(travelDemandPageBo.getUserId()), TravelDemand::getUserId, travelDemandPageBo.getUserId())
                .like(StringUtils.isNotBlank(travelDemandPageBo.getUserName()), TravelDemand::getUsername, travelDemandPageBo.getUserName())
                .like(StringUtils.isNotBlank(travelDemandPageBo.getPhone()), TravelDemand::getPhone, travelDemandPageBo.getPhone())
                .orderByDesc(TravelDemand::getCreateTime);

        IPage<TravelDemand> iPage = iTravelDemandService.page(initPage, queryWrapper);
        List<TravelDemandVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (TravelDemand record : iPage.getRecords()) {
                TravelDemandVo vo = new TravelDemandVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<TravelDemandVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public TravelDemandVo info(TravelDemandInfoBo travelDemandInfoBo) {
        TravelDemand travelDemand = iTravelDemandService.getById(travelDemandInfoBo.getId());
        if (Objects.isNull(travelDemand)) {
            throw new BizException("信息不存在");
        }

        TravelDemandVo vo = new TravelDemandVo();
        BeanUtils.copyProperties(travelDemand, vo);
        return vo;
    }

    @Override
    public void updateInfo(TravelDemandUpdateBo travelDemandUpdateBo) {
        TravelDemand travelDemand = new TravelDemand();
        BeanUtils.copyProperties(travelDemandUpdateBo, travelDemand);

        iTravelDemandService.updateById(travelDemand);
    }

    @Override
    public void delete(TravelDemandInfoBo travelDemandInfoBo) {
        iTravelDemandService.removeById(travelDemandInfoBo.getId());
    }
}
