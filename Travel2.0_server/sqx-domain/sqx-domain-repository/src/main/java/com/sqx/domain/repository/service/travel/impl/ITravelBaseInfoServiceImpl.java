package com.sqx.domain.repository.service.travel.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.domain.repository.domain.travel.BaseInfoApplyListBo;
import com.sqx.domain.repository.domain.travel.BaseInfoApplyListVo;
import com.sqx.domain.repository.domain.travel.TravelBaseInfoVo;
import com.sqx.domain.repository.domain.travel.UnRefPageBo;
import com.sqx.domain.repository.entity.travel.TravelBaseInfo;
import com.sqx.domain.repository.service.travel.ITravelBaseInfoService;
import com.sqx.domain.repository.mapper.travel.TravelBaseInfoMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author Administrator
 * @description 针对表【travel_base_info(旅游基本信息)】的数据库操作Service实现
 * @createDate 2024-08-06 15:04:08
 */
@Service
public class ITravelBaseInfoServiceImpl extends ServiceImpl<TravelBaseInfoMapper, TravelBaseInfo>
        implements ITravelBaseInfoService {

    @Resource
    private TravelBaseInfoMapper travelBaseInfoMapper;

    @Override
    public void incrView(Long baseInfoId, int num) {
        travelBaseInfoMapper.incrView(baseInfoId, num);
    }

    @Override
    public IPage<TravelBaseInfoVo> overseaPremium(Page<TravelBaseInfoVo> initPage) {
        return travelBaseInfoMapper.overseaPremium(initPage);
    }

    @Override
    public IPage<TravelBaseInfoVo> topRate(Page<TravelBaseInfoVo> initPage) {
        return travelBaseInfoMapper.topRate(initPage);
    }

    @Override
    public IPage<TravelBaseInfoVo> visaExempt(Page<TravelBaseInfoVo> initPage) {
        return travelBaseInfoMapper.visaExempt(initPage);
    }

    @Override
    public IPage<TravelBaseInfoVo> latest(Page<TravelBaseInfoVo> initPage) {
        return travelBaseInfoMapper.latest(initPage);
    }

    @Override
    public IPage<TravelBaseInfoVo> domestic(Page<TravelBaseInfoVo> initPage) {
        return travelBaseInfoMapper.domestic(initPage);
    }

    @Override
    public IPage<TravelBaseInfoVo> hot(Page<TravelBaseInfoVo> initPage) {
        return travelBaseInfoMapper.hot(initPage);
    }

    @Override
    public IPage<TravelBaseInfoVo> oversea(Page<TravelBaseInfoVo> initPage) {
        return travelBaseInfoMapper.oversea(initPage);
    }

    @Override
    public IPage<TravelBaseInfoVo> overseaType(Page<TravelBaseInfoVo> initPage, Integer type) {
        return travelBaseInfoMapper.overseaType(initPage, type);
    }

    @Override
    public IPage<TravelBaseInfoVo> unRefPage(Page<TravelBaseInfoVo> initPage, UnRefPageBo unRefPageBo) {
        return travelBaseInfoMapper.unRefPage(initPage, unRefPageBo);
    }

    @Override
    public IPage<BaseInfoApplyListVo.ApplyInfo> applyPage(Page<BaseInfoApplyListVo.ApplyInfo> initPage, BaseInfoApplyListBo baseInfoApplyListBo) {
        return this.baseMapper.applyPage(initPage, baseInfoApplyListBo);
    }

    @Override
    public List<BaseInfoApplyListVo.ApplyInfo> applyList(BaseInfoApplyListBo baseInfoApplyListBo) {
        return this.baseMapper.applyList(baseInfoApplyListBo);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void downShopBaseInfo(Long userId) {
        this.update(new TravelBaseInfo(), new LambdaUpdateWrapper<TravelBaseInfo>()
                .eq(TravelBaseInfo::getPublisherId, userId)
                .eq(TravelBaseInfo::getStatus, 1)
                .set(TravelBaseInfo::getStatus, 2)
        );
    }
}




