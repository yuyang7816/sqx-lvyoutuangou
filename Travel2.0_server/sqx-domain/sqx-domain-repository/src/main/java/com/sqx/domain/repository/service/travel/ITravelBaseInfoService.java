package com.sqx.domain.repository.service.travel;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.domain.repository.domain.travel.BaseInfoApplyListBo;
import com.sqx.domain.repository.domain.travel.BaseInfoApplyListVo;
import com.sqx.domain.repository.domain.travel.TravelBaseInfoVo;
import com.sqx.domain.repository.domain.travel.UnRefPageBo;
import com.sqx.domain.repository.entity.travel.TravelBaseInfo;

import java.util.List;

/**
* @author Administrator
* @description 针对表【travel_base_info(旅游基本信息)】的数据库操作Service
* @createDate 2024-08-06 15:04:08
*/
public interface ITravelBaseInfoService extends IService<TravelBaseInfo> {

    void incrView(Long baseInfoId, int num);

    IPage<TravelBaseInfoVo> overseaPremium(Page<TravelBaseInfoVo> initPage);

    IPage<TravelBaseInfoVo> topRate(Page<TravelBaseInfoVo> initPage);

    IPage<TravelBaseInfoVo> visaExempt(Page<TravelBaseInfoVo> initPage);

    IPage<TravelBaseInfoVo> latest(Page<TravelBaseInfoVo> initPage);

    IPage<TravelBaseInfoVo> domestic(Page<TravelBaseInfoVo> initPage);

    IPage<TravelBaseInfoVo> hot(Page<TravelBaseInfoVo> initPage);

    IPage<TravelBaseInfoVo> oversea(Page<TravelBaseInfoVo> initPage);

    IPage<TravelBaseInfoVo> overseaType(Page<TravelBaseInfoVo> initPage, Integer type);

    IPage<TravelBaseInfoVo> unRefPage(Page<TravelBaseInfoVo> initPage, UnRefPageBo unRefPageBo);

    IPage<BaseInfoApplyListVo.ApplyInfo> applyPage(Page<BaseInfoApplyListVo.ApplyInfo> initPage, BaseInfoApplyListBo baseInfoApplyListBo);

    List<BaseInfoApplyListVo.ApplyInfo> applyList(BaseInfoApplyListBo baseInfoApplyListBo);

    void downShopBaseInfo(Long userId);
}
